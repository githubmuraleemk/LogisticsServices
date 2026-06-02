package com.logistics.billing.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.logistics.billing.dto.BillingRequest;
import com.logistics.billing.dto.BillingResponse;
import com.logistics.billing.entity.CustomerInvoice;
import com.logistics.billing.entity.InvoiceParcel;
import com.logistics.billing.entity.Payment;
import com.logistics.billing.entity.RateCard;
import com.logistics.billing.entity.WeightSlab;
import com.logistics.billing.repository.CustomerInvoiceRepository;
import com.logistics.billing.repository.InvoiceParcelRepository;
import com.logistics.billing.repository.PaymentRepository;
import com.logistics.billing.repository.RateCardRepository;
import com.logistics.billing.repository.RegionalOfficeRepository;
import com.logistics.billing.repository.WeightSlabRepository;
import com.logistics.billing.service.BillingService;

@Service
public class BillingServiceImpl implements BillingService {

    private final RateCardRepository rateRepo;
    private final WeightSlabRepository slabRepo;
    private final RegionalOfficeRepository regionalRepo;
    private final PaymentRepository paymentRepo;
    private final CustomerInvoiceRepository invoiceRepo;
    private final InvoiceParcelRepository invoiceParcelRepo;

    public BillingServiceImpl(RateCardRepository rateRepo,
                              WeightSlabRepository slabRepo,
                              RegionalOfficeRepository regionalRepo,
                              PaymentRepository paymentRepo,
                              CustomerInvoiceRepository invoiceRepo,
                              InvoiceParcelRepository invoiceParcelRepo) {
        this.rateRepo = rateRepo;
        this.slabRepo = slabRepo;
        this.regionalRepo = regionalRepo;
        this.paymentRepo = paymentRepo;
        this.invoiceRepo = invoiceRepo;
        this.invoiceParcelRepo = invoiceParcelRepo;
    }

    @Override
    public BillingResponse calculateAmount(BillingRequest request) {
    	
    	System.out.println("ParcelId:..... " + request.getParcelId());
    	System.out.println("CustomerId:..... " + request.getCustomerId());
    	System.out.println("ArticleId:..... " + request.getArticleId());

        // 1. Get Zones
        Long fromZone = regionalRepo.findById(request.getFromRegionalId())
                .orElseThrow().getZoneId();

        Long toZone = regionalRepo.findById(request.getToRegionalId())
                .orElseThrow().getZoneId();

        // 2. Get Weight Slab
        //WeightSlab slab = slabRepo.findByWeight(request.getWeight());
        WeightSlab slab = slabRepo.findByWeight(request.getWeight())
                .orElseThrow(() -> new RuntimeException("No slab found for weight"));

        // 3. Get Rate Card
        /*RateCard rate = rateRepo.findRate(
                request.getArticleId(),
                fromZone,
                toZone,
                slab.getSlabId()
        );*/
        
        System.out.println("ArticleId: " + request.getArticleId());
        System.out.println("FromZone: " + fromZone);
        System.out.println("ToZone: " + toZone);
        System.out.println("SlabId: " + slab.getSlabId());
        
        RateCard rate = rateRepo.findRate(
                request.getArticleId(),
                fromZone,
                toZone,
                slab.getSlabId()
        ).orElseThrow(() -> new RuntimeException("Rate card not found"));

        double extraWeight = request.getWeight() - slab.getMinWeight();
        if (extraWeight < 0) extraWeight = 0;

        double base = rate.getBasePrice();
        double extra = extraWeight * rate.getPerKgPrice();
        
        double singleParcelAmount = base + extra;
        
     // ✅ NEW: multiply by quantity
        double totalBeforeTax = singleParcelAmount * request.getQuantity();

        //double total = base + extra;
        double tax = totalBeforeTax * 0.05; // 5% GST
        double total = totalBeforeTax + tax;

        BillingResponse response = new BillingResponse();
        response.setParcelId(request.getParcelId());
        response.setCalculatedAmount(totalBeforeTax);
        response.setBaseAmount(singleParcelAmount);
        response.setTaxAmount(tax);
        response.setTotalAmount(total);
        response.setMessage("Amount calculated");

        return response;
    }

    @Override
    public BillingResponse createPayment(BillingRequest request) {

        BillingResponse calc = calculateAmount(request);

        // 1. Save Payment
        Payment payment = new Payment();
        payment.setParcelId(request.getParcelId());
        payment.setPaymentMode(request.getPaymentMode()); 
        payment.setAmount(calc.getTotalAmount());
        payment.setPaymentStatus("PENDING");
        payment.setPaymentDate(LocalDateTime.now());
        
     // ✅ FIXED VALUES
        payment.setCalculatedAmount(calc.getCalculatedAmount());
        payment.setTaxAmount(calc.getTaxAmount());
        payment.setTotalAmount(calc.getTotalAmount());

        paymentRepo.save(payment);

        // 2. Create Invoice
        CustomerInvoice invoice = new CustomerInvoice();
        invoice.setCustomerId(request.getCustomerId());
        invoice.setInvoiceDate(java.time.LocalDate.now());
        invoice.setTotalAmount(calc.getTotalAmount());
        invoice.setPaymentStatus("PENDING");

        CustomerInvoice savedInvoice = invoiceRepo.save(invoice);

        // 3. Map Parcel to Invoice
        InvoiceParcel map = new InvoiceParcel();
        map.setInvoiceId(savedInvoice.getInvoiceId());
        map.setParcelId(request.getParcelId());

        invoiceParcelRepo.save(map);

        calc.setMessage("Payment & Invoice created");
        return calc;
    }
}