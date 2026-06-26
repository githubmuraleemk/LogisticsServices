package com.logistics.parcel.service.impl;

import com.logistics.parcel.client.BillingClient;
import com.logistics.parcel.client.InvoiceClient;
import com.logistics.parcel.client.master.MasterClient;
import com.logistics.parcel.dto.*;
import com.logistics.parcel.entity.Parcel;
import com.logistics.parcel.entity.ParcelTracking;
import com.logistics.parcel.entity.StatusMaster;
import com.logistics.parcel.exception.ResourceNotFoundException;
import com.logistics.parcel.repository.ParcelRepository;
import com.logistics.parcel.repository.ParcelTrackingRepository;
import com.logistics.parcel.repository.StatusRepository;
import com.logistics.parcel.service.ParcelService;
import com.logistics.parcel.service.master.MasterDataService;
import com.logistics.parcel.service.master.MasterService;
import com.logistics.parcel.util.ParcelStateMachine;
import com.logistics.parcel.util.TrackingNumberGenerator;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.logistics.parcel.util.SecurityUtil;
import com.logistics.parcel.security.UserContext;

@Service
public class ParcelServiceImpl implements ParcelService {

	private final ParcelRepository parcelRepository;
	private final TrackingNumberGenerator trackingNumberGenerator;
	private final ParcelTrackingRepository parcelTrackingRepository;
	private final StatusRepository statusRepository;
	private final BillingClient billingClient;
	private final MasterDataService masterDataService;
	private final MasterService masterService;
	private final InvoiceClient invoiceClient;
	private final MasterClient masterClient;

	public ParcelServiceImpl(ParcelRepository parcelRepository, TrackingNumberGenerator trackingNumberGenerator,
			ParcelTrackingRepository parcelTrackingRepository, StatusRepository statusRepository,
			BillingClient billingClient, MasterDataService masterDataService, 
			MasterService masterService, InvoiceClient invoiceClient, MasterClient masterClient) {
		this.parcelRepository = parcelRepository;
		this.trackingNumberGenerator = trackingNumberGenerator;
		this.parcelTrackingRepository = parcelTrackingRepository;
		this.statusRepository = statusRepository;
		this.billingClient = billingClient;
		this.masterDataService = masterDataService;
		this.masterService = masterService;
		this.invoiceClient = invoiceClient;
		this.masterClient = masterClient;
	}

	// =========================================================
	// 🔷 COMMON UTIL METHODS
	// =========================================================
	
	private ParcelDetailsDTO mapToParcelDetailsDTO(
	        Parcel parcel) {

	    ParcelDetailsDTO dto =
	            new ParcelDetailsDTO();

	    // Row 1

	    dto.setTrackingNumber(
	            parcel.getTrackingNumber());

	    dto.setCustomerName(
	    		masterService.getCustomerNameById(
	                    parcel.getCustomerId()));

	    dto.setContactNumber(
	            parcel.getContactNumber());

	    dto.setBookingDate(
	            parcel.getBookingDate());

	    // Row 2

	    dto.setBookingBranchName(
	    		masterService.getBranchNameById(
	                    parcel.getBookingBranchId()));

	    dto.setBookingRegionalName(
	    		masterService.getRegionalNameById(
	                    parcel.getBookingRegionalId()));

	    dto.setDestinationRegionName(
	    		masterService.getRegionalNameById(
	                    parcel.getDestinationRegionId()));

	    dto.setDestinationBranchName(
	    		masterService.getBranchNameById(
	                    parcel.getDestinationBranchId()));

	    // Row 3

	    dto.setArticleName(
	    		masterService.getArticleNameById(
	                    parcel.getArticleId()));

	    dto.setQuantity(
	            parcel.getQuantity());

	    dto.setWeight(
	            parcel.getWeight());

	    dto.setPaymentMode(
	            parcel.getPaymentMode());

	    dto.setDeliveryType(
	            parcel.getDeliveryType());

	    dto.setStatusName(
	    		masterService.getStatusCodeById(
	                    parcel.getStatusId()));

	    // Row 4

	    dto.setDestinationAddress(
	            parcel.getDestinationAddress());

	    // Future Billing

	    dto.setPaymentStatus(
	            "Pending");

	    return dto;
	}

	private Long getStatusId(String statusCode) {
		return statusRepository.findByStatusCode(statusCode).map(StatusMaster::getStatusId)
				.orElseThrow(() -> new RuntimeException("Invalid status: " + statusCode));
	}

	private String getStatusCode(Long statusId) {
		return statusRepository.findById(statusId).map(StatusMaster::getStatusCode).orElse("UNKNOWN");
	}

	private void validateTransition(Parcel parcel, String nextStatus) {

		String currentStatus = getStatusCode(parcel.getStatusId());

		boolean valid = ParcelStateMachine.isValidTransition(currentStatus, nextStatus);

		if (!valid) {
			throw new RuntimeException("Invalid transition from " + currentStatus + " to " + nextStatus);
		}
	}

	private void insertTracking(Long parcelId, Long statusId, String locationType, Long locationId, String remarks,
			Long userId) {

		ParcelTracking tracking = new ParcelTracking();
		tracking.setParcelId(parcelId);
		tracking.setStatusId(statusId);
		tracking.setLocationType(locationType);
		tracking.setLocationId(locationId);
		tracking.setEventTime(LocalDateTime.now());
		tracking.setUpdatedBy(userId);
		tracking.setRemarks(remarks);

		parcelTrackingRepository.save(tracking);
	}

	private BillingRequest buildBillingRequest(Parcel parcel, ParcelRequestDTO request) {

		BillingRequest billingRequest = new BillingRequest();

		billingRequest.setParcelId(parcel.getParcelId());
		billingRequest.setCustomerId(request.getCustomerId());
		billingRequest.setArticleId(request.getArticleId());
		billingRequest.setWeight(request.getWeight());
		billingRequest.setFromRegionalId(request.getBookingRegionalId());
		billingRequest.setToRegionalId(request.getDestinationRegionId());
		billingRequest.setQuantity(request.getQuantity());
		billingRequest.setPaymentMode(request.getPaymentMode());

		return billingRequest;
	}

	/*
	@Transactional
	public Parcel saveParcel(ParcelRequestDTO request) {

		String trackingNumber = trackingNumberGenerator.generate("SAL");
		Long userId = 1L;
		Long statusId = masterDataService.getStatusIdByCode("BOOKED");

		Parcel parcel = new Parcel();
		parcel.setTrackingNumber(trackingNumber);
		parcel.setCustomerId(request.getCustomerId());
		parcel.setBookingBranchId(request.getBookingBranchId());
		parcel.setBookingRegionalId(request.getBookingRegionalId()); // ✅ ensure this exists
		parcel.setDestinationRegionId(request.getDestinationRegionId());
		parcel.setDestinationBranchId(request.getDestinationBranchId());
		parcel.setArticleId(request.getArticleId());
		parcel.setQuantity(request.getQuantity());
		parcel.setWeight(request.getWeight());
		parcel.setPaymentMode(request.getPaymentMode());
		parcel.setDeliveryType(request.getDeliveryType());
		parcel.setDestinationAddress(request.getDestinationAddress());
		parcel.setContactNumber(request.getContactNumber());
		// parcel.setStatusId(getStatusId("BOOKED"));
		parcel.setStatusId(statusId);
		parcel.setBookingDate(LocalDateTime.now());

		Parcel savedParcel = parcelRepository.save(parcel);

		insertTracking(savedParcel.getParcelId(), savedParcel.getStatusId(), "BRANCH", request.getBookingBranchId(),
				"Parcel booked", userId);

		return savedParcel;
	}
	*/
	@Transactional
	public Parcel saveParcel(ParcelRequestDTO request) {

	    // =========================
	    // Region Code
	    // =========================
		String regionCode =
		        masterService.getRegionCodeById(
		                request.getBookingRegionalId());

		String trackingNumber =
		        trackingNumberGenerator.generate(
		                regionCode);

	    //String trackingNumber =  trackingNumberGenerator.generate(regionCode);

	    // =========================
	    // Logged In User
	    // =========================
	    //Long userId = SecurityUtil.getLoggedInUserId();
		//Long userId = 1L;
		Long userId =
		        SecurityUtil.getCurrentUserId();

		if (userId == null) {
		    throw new RuntimeException(
		            "Unable to identify logged-in user");
		}

	    Long statusId =
	            masterDataService.getStatusIdByCode("BOOKED");

	    Parcel parcel = new Parcel();

	    parcel.setTrackingNumber(trackingNumber);
	    parcel.setCustomerId(request.getCustomerId());
	    parcel.setBookingBranchId(request.getBookingBranchId());
	    parcel.setBookingRegionalId(request.getBookingRegionalId());
	    parcel.setDestinationRegionId(request.getDestinationRegionId());
	    parcel.setDestinationBranchId(request.getDestinationBranchId());
	    parcel.setArticleId(request.getArticleId());
	    parcel.setQuantity(request.getQuantity());
	    parcel.setWeight(request.getWeight());
	    parcel.setPaymentMode(request.getPaymentMode());
	    parcel.setDeliveryType(request.getDeliveryType());
	    parcel.setDestinationAddress(request.getDestinationAddress());
	    parcel.setContactNumber(request.getContactNumber());
	    parcel.setStatusId(statusId);
	    parcel.setBookingDate(LocalDateTime.now());

	    Parcel savedParcel = parcelRepository.save(parcel);

	    insertTracking(
	            savedParcel.getParcelId(),
	            savedParcel.getStatusId(),
	            "BRANCH",
	            request.getBookingBranchId(),
	            "Parcel booked",
	            userId);

	    return savedParcel;
	}

	// =========================================================
	// 📦 BOOK PARCEL
	// =========================================================

	// @Override
	// @Transactional
	/*
	 * public ParcelResponseDTO bookParcel(ParcelRequestDTO request) {
	 * 
	 * Long userId = 1L;
	 * 
	 * String trackingNumber = trackingNumberGenerator.generate("SAL");
	 * 
	 * Parcel parcel = new Parcel(); parcel.setTrackingNumber(trackingNumber);
	 * parcel.setCustomerId(request.getCustomerId());
	 * parcel.setBookingBranchId(request.getBookingBranchId());
	 * parcel.setDestinationRegionId(request.getDestinationRegionId());
	 * parcel.setDestinationBranchId(request.getDestinationBranchId());
	 * parcel.setArticleId(request.getArticleId());
	 * parcel.setQuantity(request.getQuantity());
	 * parcel.setWeight(request.getWeight());
	 * parcel.setPaymentMode(request.getPaymentMode());
	 * parcel.setDeliveryType(request.getDeliveryType());
	 * parcel.setDestinationAddress(request.getDestinationAddress());
	 * parcel.setContactNumber(request.getContactNumber());
	 * parcel.setStatusId(getStatusId("BOOKED"));
	 * parcel.setBookingDate(LocalDateTime.now());
	 * 
	 * Parcel savedParcel = parcelRepository.save(parcel);
	 * 
	 * insertTracking(savedParcel.getParcelId(), savedParcel.getStatusId(),
	 * "BRANCH", request.getBookingBranchId(), "Parcel booked", userId);
	 * 
	 * ParcelResponseDTO response = new ParcelResponseDTO();
	 * response.setTrackingNumber(trackingNumber);
	 * response.setMessage("Parcel booked successfully");
	 * 
	 * return response; }
	 * 
	 * 
	 * public ParcelResponseDTO bookParcel(ParcelRequestDTO request) {
	 * 
	 * Long userId = 1L;
	 * 
	 * // 1. Generate tracking number String trackingNumber =
	 * trackingNumberGenerator.generate("SAL");
	 * 
	 * // 2. Create Parcel Parcel parcel = new Parcel();
	 * parcel.setTrackingNumber(trackingNumber);
	 * parcel.setCustomerId(request.getCustomerId());
	 * parcel.setBookingBranchId(request.getBookingBranchId());
	 * parcel.setBookingRegionalId(request.getBookingRegionalId()); // ✅ ensure this
	 * exists parcel.setDestinationRegionId(request.getDestinationRegionId());
	 * parcel.setDestinationBranchId(request.getDestinationBranchId());
	 * parcel.setArticleId(request.getArticleId());
	 * parcel.setQuantity(request.getQuantity());
	 * parcel.setWeight(request.getWeight());
	 * parcel.setPaymentMode(request.getPaymentMode());
	 * parcel.setDeliveryType(request.getDeliveryType());
	 * parcel.setDestinationAddress(request.getDestinationAddress());
	 * parcel.setContactNumber(request.getContactNumber());
	 * parcel.setStatusId(getStatusId("BOOKED"));
	 * parcel.setBookingDate(LocalDateTime.now());
	 * 
	 * // 3. Save Parcel Parcel savedParcel = parcelRepository.save(parcel);
	 * 
	 * // 4. Insert Tracking insertTracking( savedParcel.getParcelId(),
	 * savedParcel.getStatusId(), "BRANCH", request.getBookingBranchId(),
	 * "Parcel booked", userId );
	 * 
	 * // 5. Call Billing Service (Feign) BillingResponse billingResponse; try {
	 * BillingRequest billingRequest = new BillingRequest();
	 * billingRequest.setParcelId(savedParcel.getParcelId());
	 * billingRequest.setCustomerId(request.getCustomerId());
	 * billingRequest.setArticleId(request.getArticleId());
	 * billingRequest.setWeight(request.getWeight());
	 * billingRequest.setFromRegionalId(request.getBookingRegionalId());
	 * billingRequest.setToRegionalId(request.getDestinationRegionId());
	 * 
	 * billingResponse = billingClient.createPayment(billingRequest);
	 * 
	 * } catch (Exception ex) { // ❗ VERY IMPORTANT → rollback transaction throw new
	 * RuntimeException("Billing failed. Parcel booking rolled back", ex); }
	 * 
	 * // 6. Build Response ParcelResponseDTO response = new ParcelResponseDTO();
	 * response.setParcelId(savedParcel.getParcelId()); // ✅ NEW
	 * response.setTrackingNumber(trackingNumber);
	 * response.setMessage("Parcel booked & billed successfully"); // ✅ UPDATED
	 * response.setTotalAmount(billingResponse.getTotalAmount()); // ✅ NEW
	 * 
	 * return response; }
	 */

	/*
	@Override
	public ParcelResponseDTO bookParcel(ParcelRequestDTO request) {

		// 1. Save parcel in transaction
		Parcel savedParcel = saveParcel(request);

		// 2. Call billing OUTSIDE transaction
		BillingResponse billingResponse;
		try {
			BillingRequest billingRequest = buildBillingRequest(savedParcel, request);
			billingResponse = billingClient.createPayment(billingRequest);
		} catch (Exception ex) {
			// ❗ Compensation logic (important)
			throw new RuntimeException("Billing failed after parcel creation", ex);
		}

		// 3. Build response
		ParcelResponseDTO response = new ParcelResponseDTO();
		response.setParcelId(savedParcel.getParcelId());
		response.setTrackingNumber(savedParcel.getTrackingNumber());
		response.setTotalAmount(billingResponse.getTotalAmount());
		response.setMessage("Parcel booked & billed successfully");

		return response;
	}
	*/
	
	@Override
	public ParcelResponseDTO bookParcel(
	        ParcelRequestDTO request) {

	    Parcel savedParcel = saveParcel(request);

	    BillingResponse billingResponse;

	    try {

	        BillingRequest billingRequest =
	                buildBillingRequest(
	                        savedParcel,
	                        request);

	        billingResponse =
	                billingClient.createPayment(
	                        billingRequest);

	    } catch (Exception ex) {

	        throw new RuntimeException(
	                "Billing failed after parcel creation",
	                ex);
	    }

	    // NEW
	    /*
	    createInvoice(
	            savedParcel,
	            request,
	            billingResponse);
	            */
	    InvoiceResponse invoiceResponse =
	            createInvoice(
	                    savedParcel,
	                    request,
	                    billingResponse);

	    ParcelResponseDTO response =
	            new ParcelResponseDTO();

	    response.setParcelId(
	            savedParcel.getParcelId());

	    response.setTrackingNumber(
	            savedParcel.getTrackingNumber());

	    response.setTotalAmount(
	            billingResponse.getTotalAmount());	 
	    
	    response.setBookingDate(
	            savedParcel.getBookingDate());

	    if (invoiceResponse != null) {

	        response.setInvoiceNumber(
	                invoiceResponse.getInvoiceNumber());
	    }

	    response.setMessage(
	            "Parcel booked, billed & invoice generated successfully");
	    
	    response.setInvoiceId(invoiceResponse.getId());
	    
	    return response;
	}
	
	private InvoiceResponse createInvoice(
	        Parcel savedParcel,
	        ParcelRequestDTO request,
	        BillingResponse billingResponse) {

	    try {

	        InvoiceCreateRequest invoiceRequest =
	                new InvoiceCreateRequest();

	        // Basic Details
	        invoiceRequest.setBookingDate(
	                savedParcel.getBookingDate());

	        invoiceRequest.setParcelId(
	                savedParcel.getParcelId());

	        invoiceRequest.setTrackingNumber(
	                savedParcel.getTrackingNumber());

	        // Regional / Branch
	        invoiceRequest.setRegionalOfficeId(
	                request.getBookingRegionalId());

	        invoiceRequest.setBranchOfficeId(
	                request.getBookingBranchId());

	        invoiceRequest.setRegionalOfficeName(
	                masterClient.getRegionalName(
	                        request.getBookingRegionalId()));

	        invoiceRequest.setBranchOfficeName(
	                masterClient.getBranchName(
	                        request.getBookingBranchId()));

	        invoiceRequest.setDestinationRegionName(
	                masterClient.getRegionalName(
	                        request.getDestinationRegionId()));

	        invoiceRequest.setDestinationBranchName(
	                masterClient.getBranchName(
	                        request.getDestinationBranchId()));
	        
	        invoiceRequest.setFromBranch(
	                masterClient.getBranchName(
	                        request.getBookingBranchId()));

	        invoiceRequest.setToBranch(
	                masterClient.getBranchName(
	                        request.getDestinationBranchId()));
	        
	        invoiceRequest.setRegionalCode(
	                masterClient.getRegionalCode(
	                        request.getBookingRegionalId()));

	        // Customer
	        invoiceRequest.setCustomerName(
	                masterClient.getCustomerName(
	                        request.getCustomerId()));

	        // Mobile not available currently
	        invoiceRequest.setCustomerMobile(null);

	        // Parcel Details
	        invoiceRequest.setDestinationAddress(
	                request.getDestinationAddress());

	        invoiceRequest.setDestinationContact(
	                request.getContactNumber());

	        invoiceRequest.setArticleName(
	                masterClient.getArticleName(
	                        request.getArticleId()));

	        invoiceRequest.setActualWeight(
	                java.math.BigDecimal.valueOf(
	                        savedParcel.getWeight()));

	        invoiceRequest.setChargedWeight(
	                java.math.BigDecimal.valueOf(
	                        savedParcel.getWeight()));

	        invoiceRequest.setPaymentMode(
	                savedParcel.getPaymentMode());

	        // Charges
	        /*
	        invoiceRequest.setFreightCharge(
	                java.math.BigDecimal.valueOf(
	                        billingResponse.getBaseAmount()));
	                        */
	        invoiceRequest.setFreightCharge(
	                billingResponse.getBaseAmount() != null
	                        ? BigDecimal.valueOf(
	                                billingResponse.getBaseAmount())
	                        : BigDecimal.ZERO);

	        invoiceRequest.setPackingCharge(
	                java.math.BigDecimal.ZERO);

	        invoiceRequest.setInsuranceCharge(
	                java.math.BigDecimal.ZERO);

	        /*
	        invoiceRequest.setGstAmount(
	                java.math.BigDecimal.valueOf(
	                        billingResponse.getTaxAmount()));
	                        */
	        invoiceRequest.setGstAmount(
	                billingResponse.getTaxAmount() != null
	                        ? BigDecimal.valueOf(
	                                billingResponse.getTaxAmount())
	                        : BigDecimal.ZERO);

	        /*
	        invoiceRequest.setTotalAmount(
	                java.math.BigDecimal.valueOf(
	                        billingResponse.getTotalAmount()));
	                        */
	        
	        invoiceRequest.setTotalAmount(
	                billingResponse.getTotalAmount() != null
	                        ? BigDecimal.valueOf(
	                                billingResponse.getTotalAmount())
	                        : BigDecimal.ZERO);

	        // User
	        invoiceRequest.setCreatedBy(
	                SecurityUtil.getCurrentUserId());

	        // Create Invoice
	        /*
	        invoiceClient.createInvoice(
	                invoiceRequest);
	                */
	        
	        InvoiceResponse invoiceResponse =
	                invoiceClient.createInvoice(
	                        invoiceRequest);
	        
	        return invoiceResponse;

	    } catch (Exception ex) {

	    	System.err.println(
	    	        "Invoice creation failed for parcel "
	    	                + savedParcel.getParcelId());

	    	ex.printStackTrace();

	    	return null;
	    }
	}

	public ParcelResponse getParcelByTrackingId(String trackingId) {

		Parcel parcel = parcelRepository.findByTrackingNumber(trackingId)
				.orElseThrow(() -> new RuntimeException("Parcel not found: " + trackingId));

		StatusMaster statusMaster = statusRepository.findById(parcel.getStatusId())
				.orElseThrow(() -> new RuntimeException("Status not found for id: " + parcel.getStatusId()));

		ParcelResponse response = new ParcelResponse();
		response.setTrackingId(parcel.getTrackingNumber());
		response.setStatus(statusMaster.getStatusCode());

		return response;
	}

	public void updateParcelStatus(ParcelStatusUpdateRequest request) {

		// 1. Find parcel using tracking number
		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingId())
				.orElseThrow(() -> new RuntimeException("Parcel not found: " + request.getTrackingId()));

		// 2. Find status from master table
		StatusMaster statusMaster = statusRepository.findByStatusCode(request.getStatus())
				.orElseThrow(() -> new RuntimeException("Invalid status: " + request.getStatus()));

		// 3. Update current parcel status
		parcel.setStatusId(statusMaster.getStatusId().longValue());
		parcelRepository.save(parcel);

		// 4. Create tracking history
		ParcelTracking tracking = new ParcelTracking();
		tracking.setParcelId(parcel.getParcelId());
		tracking.setStatusId(statusMaster.getStatusId().longValue());
		tracking.setLocationType(request.getLocationType());
		tracking.setLocationId(request.getLocationId());

		parcelTrackingRepository.save(tracking);
	}

	public List<Parcel> getAllParcels() {

		UserContext user = SecurityUtil.getCurrentUser();

		if ("SUPER_ADMIN".equals(user.getRole())) {
			return parcelRepository.findAll();
		}

		return parcelRepository.findByBookingBranchId(user.getBranchId());
	}

	@Override
	public List<ParcelSummaryDTO> getParcelsByIds(List<Long> ids) {

		if (ids == null || ids.isEmpty()) {
			return new ArrayList<>();
		}

		List<Parcel> parcels = parcelRepository.findAllById(ids);

		return parcels.stream().map(parcel -> {
			ParcelSummaryDTO dto = new ParcelSummaryDTO();
			dto.setParcelId(parcel.getParcelId());
			dto.setTrackingNumber(parcel.getTrackingNumber());
			dto.setWeight(parcel.getWeight());
			dto.setFromCity(parcel.getBookingRegionalId());
			dto.setToCity(parcel.getDestinationRegionId());
			return dto;
		}).toList();
	}

	@Override
	public Parcel getParcelById(Long id) {

		return parcelRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Parcel not found with ID: " + id));
	}
	
	@Override
	public ParcelDetailsDTO getParcelDetails(
	        Long parcelId) {

	    Parcel parcel =
	            parcelRepository
	                    .findById(parcelId)
	                    .orElseThrow(
	                            () ->
	                                    new ResourceNotFoundException(
	                                            "Parcel not found with ID: "
	                                                    + parcelId
	                                    )
	                    );

	    return mapToParcelDetailsDTO(
	            parcel
	    );
	}
	
	

	// =========================================================
	// 🚚 DISPATCH (Branch → Regional)
	// =========================================================

	@Override
	@Transactional
	public void dispatchParcel(DispatchRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// validateTransition(parcel, "IN_TRANSIT");
		validateTransition(parcel, "IN_TRANSIT_TO_REGIONAL");

		// Long statusId = getStatusId("IN_TRANSIT");
		Long statusId = getStatusId("IN_TRANSIT_TO_REGIONAL");
		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "BRANCH", request.getFromBranchId(),
				"Parcel dispatched from branch", userId);

		insertTracking(parcel.getParcelId(), statusId, "VEHICLE", request.getVehicleId(),
				"Parcel in transit via vehicle", userId);
	}

	// =========================================================
	// 🏢 ARRIVE REGIONAL
	// =========================================================

	@Override
	@Transactional
	public void markArrivedRegional(ArriveRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// validateTransition(parcel, "ARRIVED_REGIONAL");
		validateTransition(parcel, "ARRIVED_AT_REGIONAL");

		// Long statusId = getStatusId("ARRIVED_REGIONAL");
		Long statusId = getStatusId("ARRIVED_AT_REGIONAL");

		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "REGIONAL", request.getRegionalId(),
				"Parcel arrived at regional office", userId);
	}

	// =========================================================
	// 🚛 DISPATCH TO DESTINATION REGIONAL
	// =========================================================

	@Override
	@Transactional
	public void dispatchToDestinationRegional(DispatchToDestinationRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// validateTransition(parcel, "IN_TRANSIT");
		validateTransition(parcel, "IN_TRANSIT_TO_DESTINATION_REGION");

		// Long statusId = getStatusId("IN_TRANSIT");
		Long statusId = getStatusId("IN_TRANSIT_TO_DESTINATION_REGION");
		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "REGIONAL", request.getFromRegionalId(),
				"Dispatched from origin regional", userId);

		insertTracking(parcel.getParcelId(), statusId, "VEHICLE", request.getVehicleId(),
				"In transit to destination regional", userId);
	}

	// =========================================================
	// 📍 ARRIVE DESTINATION REGIONAL
	// =========================================================

	@Override
	@Transactional
	public void markArrivedDestinationRegional(ArriveDestinationDTO request) {

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// validateTransition(parcel, "ARRIVED_DESTINATION");
		validateTransition(parcel, "ARRIVED_AT_DESTINATION_REGION");

		// Long statusId = getStatusId("ARRIVED_DESTINATION");
		Long statusId = getStatusId("ARRIVED_AT_DESTINATION_REGION");

		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "REGIONAL", request.getRegionalId(),
				"Arrived at destination regional", 1L);
	}

	// =========================================================
	// 🏬 MOVE TO DESTINATION BRANCH
	// =========================================================

	@Override
	@Transactional
	public void moveToDestinationBranch(MoveToBranchRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// validateTransition(parcel, "IN_DEST_BRANCH");
		validateTransition(parcel, "ARRIVED_AT_BRANCH");

		// Long statusId = getStatusId("IN_DEST_BRANCH");
		Long statusId = getStatusId("ARRIVED_AT_BRANCH");

		parcel.setStatusId(statusId);
		parcel.setDestinationBranchId(request.getBranchId());
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "BRANCH", request.getBranchId(),
				"Parcel moved to destination branch", userId);
	}

	// =========================================================
	// 🚚 OUT FOR DELIVERY
	// =========================================================

	/*
	 * @Override
	 * 
	 * @Transactional public void markOutForDelivery(OutForDeliveryRequestDTO
	 * request) {
	 * 
	 * Long userId = 1L;
	 * 
	 * Parcel parcel = parcelRepository
	 * .findByTrackingNumber(request.getTrackingNumber()) .orElseThrow(() -> new
	 * RuntimeException("Parcel not found"));
	 * 
	 * validateTransition(parcel, "OUT_FOR_DELIVERY");
	 * 
	 * Long statusId = getStatusId("OUT_FOR_DELIVERY");
	 * 
	 * parcel.setStatusId(statusId); parcelRepository.save(parcel);
	 * 
	 * insertTracking(parcel.getParcelId(), statusId, "VEHICLE",
	 * request.getDeliveryVehicleId(), "Parcel out for delivery", userId); }
	 */

	@Override
	@Transactional
	public void markOutForDelivery(OutForDeliveryRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// Validate transition
		validateTransition(parcel, "OUT_FOR_DELIVERY");

		Long statusId = getStatusId("OUT_FOR_DELIVERY");

		parcel.setStatusId(statusId);

		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "VEHICLE", request.getDeliveryVehicleId(),
				"Parcel loaded for door delivery", userId);
	}

	// =========================================================
	// 📦 DELIVER PARCEL
	// =========================================================

	/*
	 * @Override
	 * 
	 * @Transactional public void deliverParcel(DeliverParcelRequestDTO request) {
	 * 
	 * Long userId = 1L;
	 * 
	 * Parcel parcel = parcelRepository
	 * .findByTrackingNumber(request.getTrackingNumber()) .orElseThrow(() -> new
	 * RuntimeException("Parcel not found"));
	 * 
	 * validateTransition(parcel, "DELIVERED");
	 * 
	 * Long statusId = getStatusId("DELIVERED");
	 * 
	 * parcel.setStatusId(statusId); parcelRepository.save(parcel);
	 * 
	 * insertTracking(parcel.getParcelId(), statusId, "BRANCH",
	 * request.getBranchId(), "Parcel delivered to customer", userId); }
	 */

	@Override
	@Transactional
	public void deliverParcel(DeliverParcelRequestDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// Validate state transition
		validateTransition(parcel, "DELIVERED");

		Long statusId = getStatusId("DELIVERED");

		parcel.setStatusId(statusId);

		parcelRepository.save(parcel);

		// Tracking Entry
		insertTracking(parcel.getParcelId(), statusId, "BRANCH", parcel.getDestinationBranchId(),
				"Parcel delivered to customer", userId);
	}

	@Override
	@Transactional
	public void dispatchToDestinationBranch(DispatchToBranchRequestDTO request) {

		Long userId = 1L;

		// 1️⃣ Fetch Parcel
		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// 2️⃣ Validate Transition
		// validateTransition(parcel, "IN_TRANSIT");
		validateTransition(parcel, "IN_TRANSIT_TO_BRANCH");

		// 3️⃣ Update Status → IN_TRANSIT
		// Long statusId = getStatusId("IN_TRANSIT");
		Long statusId = getStatusId("IN_TRANSIT_TO_BRANCH");

		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		// 4️⃣ Tracking Entries

		// 🔹 Dispatch from Destination Regional
		insertTracking(parcel.getParcelId(), statusId, "REGIONAL", request.getFromRegionalId(),
				"Dispatched from destination regional", userId);

		// 🔹 Transit via Vehicle
		insertTracking(parcel.getParcelId(), statusId, "VEHICLE", request.getVehicleId(),
				"In transit to destination branch", userId);
	}

	@Override
	@Transactional
	public void markArrivedDestinationBranch(ArriveDestinationBranchDTO request) {

		Long userId = 1L;

		Parcel parcel = parcelRepository.findByTrackingNumber(request.getTrackingNumber())
				.orElseThrow(() -> new RuntimeException("Parcel not found"));

		// ✅ VALIDATE
		// validateTransition(parcel, "ARRIVED_DEST_BRANCH");
		validateTransition(parcel, "ARRIVED_AT_BRANCH");

		// Long statusId = getStatusId("ARRIVED_DEST_BRANCH");
		Long statusId = getStatusId("ARRIVED_AT_BRANCH");

		parcel.setStatusId(statusId);
		parcelRepository.save(parcel);

		insertTracking(parcel.getParcelId(), statusId, "BRANCH", request.getBranchId(),
				"Parcel arrived at destination branch", userId);
	}

	// Bulk operations

	@Override
	@Transactional
	public void dispatchParcelBulk(DispatchBulkRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			DispatchRequestDTO singleRequest = new DispatchRequestDTO();

			singleRequest.setTrackingNumber(trackingNumber);

			singleRequest.setVehicleId(request.getVehicleId());

			singleRequest.setFromBranchId(request.getFromBranchId());

			singleRequest.setToRegionalId(request.getToRegionalId());

			dispatchParcel(singleRequest);
		}
	}

	/*
	 * public List<Parcel> getReadyForDispatchParcels() {
	 * 
	 * Long bookedStatusId = getStatusId("BOOKED");
	 * 
	 * return parcelRepository .findByStatusId(bookedStatusId); }
	 */

	@Override
	public List<Parcel> getReadyForDispatchParcels(Long branchId) {

		Long bookedStatusId = getStatusId("BOOKED");

		return parcelRepository.findByBookingBranchIdAndStatusId(branchId, bookedStatusId);
	}

	@Override
	public List<Parcel> getRegionalBookedParcels(Long regionalId) {

		/*
		 * Long inTransitStatusId = getStatusId("IN_TRANSIT");
		 */

		Long inTransitStatusId = getStatusId("IN_TRANSIT_TO_REGIONAL");

		return parcelRepository
				// .findByDestinationRegionIdAndStatusId(
				.findByBookingRegionalIdAndStatusId(regionalId, inTransitStatusId);
	}

	@Override
	@Transactional
	public void arriveParcelsBulk(BulkArriveRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			Parcel parcel = parcelRepository.findByTrackingNumber(trackingNumber)
					.orElseThrow(() -> new RuntimeException("Parcel not found: " + trackingNumber));

			/*
			 * validateTransition( parcel, "ARRIVED_REGIONAL" );
			 */

			validateTransition(parcel, "ARRIVED_AT_REGIONAL");

			/*
			 * Long statusId = getStatusId("ARRIVED_REGIONAL");
			 * 
			 */
			Long statusId = getStatusId("ARRIVED_AT_REGIONAL");

			parcel.setStatusId(statusId);

			parcelRepository.save(parcel);

			insertTracking(parcel.getParcelId(), statusId, "REGIONAL", request.getRegionalId(),
					"Parcel arrived at regional office", 1L);
		}
	}

	@Override
	@Transactional
	public void dispatchToDestinationRegionalBulk(DispatchToDestinationBulkRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			DispatchToDestinationRequestDTO dto = new DispatchToDestinationRequestDTO();

			dto.setTrackingNumber(trackingNumber);
			dto.setVehicleId(request.getVehicleId());
			dto.setFromRegionalId(request.getFromRegionalId());
			dto.setToRegionalId(request.getToRegionalId());

			dispatchToDestinationRegional(dto);
		}
	}

	@Override
	@Transactional
	public void markArrivedDestinationRegionalBulk(ArriveDestinationBulkDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			ArriveDestinationDTO dto = new ArriveDestinationDTO();

			dto.setTrackingNumber(trackingNumber);
			dto.setRegionalId(request.getRegionalId());

			markArrivedDestinationRegional(dto);
		}
	}

	@Override
	public List<Parcel> getReadyForDestinationParcels(Long regionalId) {

		Long statusId = getStatusId("ARRIVED_AT_REGIONAL");

		return parcelRepository.findByBookingRegionalIdAndStatusId(regionalId, statusId);
	}

	@Override
	public List<Parcel> getArrivedDestinationParcels(Long regionalId) {

		Long statusId = getStatusId("IN_TRANSIT_TO_DESTINATION_REGION");

		return parcelRepository.findByDestinationRegionIdAndStatusId(regionalId, statusId);
	}

	@Override
	public List<Parcel> getReadyForBranchDispatch(Long regionalId) {

		Long statusId = getStatusId("ARRIVED_AT_DESTINATION_REGION");

		/*
		 * return parcelRepository .findByDestinationRegionIdAndStatusId( regionalId,
		 * statusId );
		 */

		return parcelRepository.findByDestinationRegionIdAndStatusId(regionalId, statusId);
	}

	@Override
	@Transactional
	public void dispatchToDestinationBranchBulk(DispatchToBranchBulkRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			DispatchToBranchRequestDTO dto = new DispatchToBranchRequestDTO();

			dto.setTrackingNumber(trackingNumber);

			dto.setVehicleId(request.getVehicleId());

			dto.setFromRegionalId(request.getFromRegionalId());

			dto.setToBranchId(request.getToBranchId());

			dispatchToDestinationBranch(dto);
		}
	}

	@Override
	public List<Parcel> getArrivedBranchParcels(Long branchId) {

		Long statusId = getStatusId("IN_TRANSIT_TO_BRANCH");

		return parcelRepository.findByDestinationBranchIdAndStatusId(branchId, statusId);
	}

	@Override
	@Transactional
	public void moveToDestinationBranchBulk(MoveToBranchBulkRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			MoveToBranchRequestDTO dto = new MoveToBranchRequestDTO();

			dto.setTrackingNumber(trackingNumber);

			dto.setBranchId(request.getBranchId());

			moveToDestinationBranch(dto);
		}
	}

	@Override
	public List<Parcel> getReadyForDeliveryParcels(Long branchId) {

		Long statusId = getStatusId("ARRIVED_AT_BRANCH");

		/*
		 * return parcelRepository .findByDestinationBranchIdAndStatusId( branchId,
		 * statusId );
		 */

		return parcelRepository.findByDestinationBranchIdAndStatusIdAndDeliveryType(branchId, statusId, "PICKUP");
	}

	/*
	 * @Override
	 * 
	 * @Transactional public void markOutForDeliveryBulk(
	 * OutForDeliveryBulkRequestDTO request) {
	 * 
	 * for (String trackingNumber : request.getTrackingNumbers()) {
	 * 
	 * OutForDeliveryRequestDTO dto = new OutForDeliveryRequestDTO();
	 * 
	 * dto.setTrackingNumber( trackingNumber );
	 * 
	 * dto.setDeliveryVehicleId( request.getDeliveryVehicleId() );
	 * 
	 * dto.setBranchId( request.getBranchId() );
	 * 
	 * markOutForDelivery(dto); } }
	 */

	@Override
	@Transactional
	public void markOutForDeliveryBulk(OutForDeliveryBulkRequestDTO request) {

		Long userId = 1L;

		Long statusId = getStatusId("OUT_FOR_DELIVERY");

		for (Long parcelId : request.getParcelIds()) {

			Parcel parcel = parcelRepository.findById(parcelId)
					.orElseThrow(() -> new RuntimeException("Parcel not found : " + parcelId));

			validateTransition(parcel, "OUT_FOR_DELIVERY");

			parcel.setStatusId(statusId);

			parcelRepository.save(parcel);

			insertTracking(parcel.getParcelId(), statusId, "VEHICLE", request.getDeliveryVehicleId(),
					"Parcel loaded for door delivery", userId);
		}
	}

	@Override
	@Transactional
	public void deliverParcelBulk(DeliverParcelBulkRequestDTO request) {

		for (String trackingNumber : request.getTrackingNumbers()) {

			DeliverParcelRequestDTO dto = new DeliverParcelRequestDTO();

			dto.setTrackingNumber(trackingNumber);

			dto.setBranchId(request.getBranchId());

			deliverParcel(dto);
		}
	}

	@Override
	public List<Parcel> getOutForDeliveryParcels(Long branchId) {

		Long statusId = getStatusId(
				// "OUT_FOR_DELIVERY"
				"ARRIVED_AT_BRANCH");

		return parcelRepository.findByDestinationBranchIdAndStatusIdAndDeliveryType(branchId, statusId,
				"DOOR_DELIVERY");
	}

	/*
	 * @Override public List<Parcel> getDoorDeliveryParcels( Long branchId) {
	 * 
	 * Long statusId = getStatusId( "IN_TRANSIT_DOOR_DELIVERY" );
	 * 
	 * return parcelRepository .findByDestinationBranchIdAndStatusIdAndDeliveryType(
	 * branchId, statusId, "DOOR_DELIVERY" ); }
	 */

	@Override
	public List<Parcel> getDoorDeliveryParcels(Long branchId) {

		Long outForDeliveryId = getStatusId("OUT_FOR_DELIVERY");

		Long transitId = getStatusId("IN_TRANSIT_DOOR_DELIVERY");

		return parcelRepository.findByDestinationBranchIdAndDeliveryTypeAndStatusIdIn(branchId, "DOOR_DELIVERY",
				List.of(outForDeliveryId, transitId));
	}

	// =========================================================
	// 📊 MYREGIONAL DASHBOARD COUNTS
	// =========================================================

	@Override
	public long getRegionalBookedParcelCount(Long regionalId) {

		Long statusId = getStatusId("IN_TRANSIT_TO_REGIONAL");

		return parcelRepository.countByBookingRegionalIdAndStatusId(regionalId, statusId);
	}

	@Override
	public long getReadyForDestinationCount(Long regionalId) {

		Long statusId = getStatusId("ARRIVED_AT_REGIONAL");

		return parcelRepository.countByBookingRegionalIdAndStatusId(regionalId, statusId);
	}

	@Override
	public long getArrivedDestinationCount(Long regionalId) {

		Long statusId = getStatusId("IN_TRANSIT_TO_DESTINATION_REGION");

		return parcelRepository.countByDestinationRegionIdAndStatusId(regionalId, statusId);
	}

	@Override
	public long getReadyForBranchDispatchCount(Long regionalId) {

		Long statusId = getStatusId("ARRIVED_AT_DESTINATION_REGION");

		return parcelRepository.countByDestinationRegionIdAndStatusId(regionalId, statusId);
	}
	
	// =========================================================
	// 📊 MYBRANCH DASHBOARD COUNTS
	// =========================================================

	@Override
	public long getBookedParcelCount(
	        Long branchId) {

	    Long statusId =
	            getStatusId(
	                    "BOOKED"
	            );

	    return parcelRepository
	            .countByBookingBranchIdAndStatusId(
	                    branchId,
	                    statusId
	            );
	}

	@Override
	public long getArrivedParcelCount(
	        Long branchId) {

	    Long statusId =
	            getStatusId(
	                    "IN_TRANSIT_TO_BRANCH"
	            );

	    return parcelRepository
	            .countByDestinationBranchIdAndStatusId(
	                    branchId,
	                    statusId
	            );
	}

	@Override
	public long getShiftToRegionalCount(
	        Long branchId) {

	    Long statusId =
	            getStatusId(
	                    "BOOKED"
	            );

	    return parcelRepository
	            .countByBookingBranchIdAndStatusId(
	                    branchId,
	                    statusId
	            );
	}

	@Override
	public long getReadyForDeliveryCount(
	        Long branchId) {

	    Long statusId =
	            getStatusId(
	                    "ARRIVED_AT_BRANCH"
	            );

	    return parcelRepository
	            .countByDestinationBranchIdAndStatusIdAndDeliveryType(
	                    branchId,
	                    statusId,
	                    "PICKUP"
	            );
	}

	@Override
	public long getOutForDeliveryCount(
	        Long branchId) {

	    Long statusId =
	            getStatusId(
	                    "ARRIVED_AT_BRANCH"
	            );

	    return parcelRepository
	            .countByDestinationBranchIdAndStatusIdAndDeliveryType(
	                    branchId,
	                    statusId,
	                    "DOOR_DELIVERY"
	            );
	}

	@Override
	public long getDoorDeliveryCount(
	        Long branchId) {

	    Long outForDeliveryId =
	            getStatusId(
	                    "OUT_FOR_DELIVERY"
	            );

	    Long transitId =
	            getStatusId(
	                    "IN_TRANSIT_DOOR_DELIVERY"
	            );

	    return parcelRepository
	            .countByDestinationBranchIdAndDeliveryTypeAndStatusIdIn(
	                    branchId,
	                    "DOOR_DELIVERY",
	                    List.of(
	                            outForDeliveryId,
	                            transitId
	                    )
	            );
	}

}