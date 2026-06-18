package com.logistics.invoice.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.logistics.invoice.dto.InvoiceCreateRequest;
import com.logistics.invoice.dto.InvoiceResponse;
import com.logistics.invoice.entity.Invoice;

@Component
public class InvoiceMapper {

    public Invoice toEntity(InvoiceCreateRequest request) {

        Invoice invoice = new Invoice();

        invoice.setBookingDate(request.getBookingDate());

        invoice.setParcelId(request.getParcelId());
        invoice.setTrackingNumber(request.getTrackingNumber());

        invoice.setRegionalOfficeId(request.getRegionalOfficeId());
        invoice.setRegionalOfficeName(request.getRegionalOfficeName());

        invoice.setBranchOfficeId(request.getBranchOfficeId());
        invoice.setBranchOfficeName(request.getBranchOfficeName());

        invoice.setCustomerName(request.getCustomerName());
        invoice.setCustomerMobile(request.getCustomerMobile());

        invoice.setDestinationRegionName(
                request.getDestinationRegionName());

        invoice.setDestinationBranchName(
                request.getDestinationBranchName());

        invoice.setDestinationAddress(
                request.getDestinationAddress());

        invoice.setDestinationContact(
                request.getDestinationContact());

        invoice.setArticleName(request.getArticleName());

        invoice.setActualWeight(request.getActualWeight());
        invoice.setChargedWeight(request.getChargedWeight());

        invoice.setFreightCharge(request.getFreightCharge());
        invoice.setPackingCharge(request.getPackingCharge());
        invoice.setInsuranceCharge(request.getInsuranceCharge());
        invoice.setGstAmount(request.getGstAmount());

        invoice.setTotalAmount(request.getTotalAmount());

        invoice.setPaymentMode(request.getPaymentMode());

        invoice.setCreatedBy(request.getCreatedBy());

        return invoice;
    }

    public InvoiceResponse toResponse(Invoice invoice) {

        InvoiceResponse response = new InvoiceResponse();
        
        response.setBookingDate(
                invoice.getBookingDate());

        response.setId(invoice.getId());

        response.setInvoiceNumber(invoice.getInvoiceNumber());

        response.setInvoiceDate(invoice.getInvoiceDate());

        response.setParcelId(invoice.getParcelId());

        response.setTrackingNumber(invoice.getTrackingNumber());

        response.setCustomerName(invoice.getCustomerName());
        response.setCustomerMobile(invoice.getCustomerMobile());

        response.setRegionalOfficeName(
                invoice.getRegionalOfficeName());

        response.setBranchOfficeName(
                invoice.getBranchOfficeName());

        response.setDestinationRegionName(
                invoice.getDestinationRegionName());

        response.setDestinationBranchName(
                invoice.getDestinationBranchName());

        response.setDestinationAddress(
                invoice.getDestinationAddress());

        response.setDestinationContact(
                invoice.getDestinationContact());

        response.setArticleName(invoice.getArticleName());

        response.setTotalAmount(invoice.getTotalAmount());

        response.setPaymentMode(invoice.getPaymentMode());

        response.setStatus(invoice.getStatus());
        
        response.setActualWeight(
                invoice.getActualWeight());

        response.setChargedWeight(
                invoice.getChargedWeight());

        response.setFreightCharge(
                invoice.getFreightCharge());

        response.setPackingCharge(
                invoice.getPackingCharge());

        response.setInsuranceCharge(
                invoice.getInsuranceCharge());

        response.setGstAmount(
                invoice.getGstAmount());

        response.setFromBranch(
                invoice.getFromBranch());

        response.setToBranch(
                invoice.getToBranch());

        return response;
    }
}
