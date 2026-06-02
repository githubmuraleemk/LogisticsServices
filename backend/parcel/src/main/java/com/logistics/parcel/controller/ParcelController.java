package com.logistics.parcel.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.parcel.dto.ArriveDestinationBranchDTO;
import com.logistics.parcel.dto.ArriveDestinationBulkDTO;
import com.logistics.parcel.dto.ArriveDestinationDTO;
import com.logistics.parcel.dto.ArriveRequestDTO;
import com.logistics.parcel.dto.BranchDashboardCountDTO;
import com.logistics.parcel.dto.BulkArriveRequestDTO;
import com.logistics.parcel.dto.DeliverParcelBulkRequestDTO;
import com.logistics.parcel.dto.DeliverParcelRequestDTO;
import com.logistics.parcel.dto.DispatchBulkRequestDTO;
import com.logistics.parcel.dto.DispatchRequestDTO;
import com.logistics.parcel.dto.DispatchToBranchBulkRequestDTO;
import com.logistics.parcel.dto.DispatchToBranchRequestDTO;
import com.logistics.parcel.dto.DispatchToDestinationBulkRequestDTO;
import com.logistics.parcel.dto.DispatchToDestinationRequestDTO;
import com.logistics.parcel.dto.MoveToBranchBulkRequestDTO;
import com.logistics.parcel.dto.MoveToBranchRequestDTO;
import com.logistics.parcel.dto.OutForDeliveryBulkRequestDTO;
import com.logistics.parcel.dto.OutForDeliveryRequestDTO;
import com.logistics.parcel.dto.ParcelDetailsDTO;
import com.logistics.parcel.dto.ParcelRequestDTO;
import com.logistics.parcel.dto.ParcelResponse;
import com.logistics.parcel.dto.ParcelResponseDTO;
import com.logistics.parcel.dto.ParcelStatusUpdateRequest;
import com.logistics.parcel.dto.ParcelSummaryDTO;
import com.logistics.parcel.dto.RegionalDashboardCountDTO;
import com.logistics.parcel.service.ParcelService;

import com.logistics.parcel.entity.Parcel;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/parcels")

public class ParcelController {

	private final ParcelService parcelService;

	public ParcelController(ParcelService parcelService) {
		this.parcelService = parcelService;
	}

	@PostMapping
	public ResponseEntity<ParcelResponseDTO> bookParcel(@Valid @RequestBody ParcelRequestDTO request) {

		return ResponseEntity.ok(parcelService.bookParcel(request));
	}

	@PostMapping("/dispatch")
	public ResponseEntity<String> dispatchParcel(@RequestBody DispatchRequestDTO request) {

		parcelService.dispatchParcel(request);
		return ResponseEntity.ok("Parcel dispatched successfully");
	}

	@PostMapping("/arrive")
	public ResponseEntity<String> arriveParcel(@RequestBody ArriveRequestDTO request) {

		parcelService.markArrivedRegional(request);
		return ResponseEntity.ok("Parcel arrived at regional office");
	}

	@PostMapping("/out-for-delivery")
	public ResponseEntity<String> outForDelivery(@RequestBody OutForDeliveryRequestDTO request) {

		parcelService.markOutForDelivery(request);
		return ResponseEntity.ok("Parcel out for delivery");
	}

	@PostMapping("/move-to-branch")
	public ResponseEntity<String> moveToBranch(@RequestBody MoveToBranchRequestDTO request) {

		parcelService.moveToDestinationBranch(request);
		return ResponseEntity.ok("Parcel moved to destination branch");
	}

	@PostMapping("/move-to-region")
	public ResponseEntity<String> moveToRegion(@RequestBody DispatchToDestinationRequestDTO request) {

		parcelService.dispatchToDestinationRegional(request);
		return ResponseEntity.ok("Parcel moved to regional destination");
	}

	@PostMapping("/arrive-destination")
	public ResponseEntity<String> arriveDestination(@RequestBody ArriveDestinationDTO request) {

		parcelService.markArrivedDestinationRegional(request);
		return ResponseEntity.ok("Parcel arrived at destination regional office");
	}

	@PostMapping("/dispatch-to-branch")
	public ResponseEntity<String> dispatchToBranch(@RequestBody DispatchToBranchRequestDTO request) {

		parcelService.dispatchToDestinationBranch(request);
		return ResponseEntity.ok("Parcel dispatched to destination branch");
	}

	@PostMapping("/deliver")
	public ResponseEntity<String> deliverParcel(@RequestBody DeliverParcelRequestDTO request) {

		parcelService.deliverParcel(request);
		return ResponseEntity.ok("Parcel delivered successfully");
	}

	@PostMapping("/arrive-destination-branch")
	public ResponseEntity<String> arriveDestinationBranch(@RequestBody ArriveDestinationBranchDTO request) {

		parcelService.markArrivedDestinationBranch(request);
		return ResponseEntity.ok("Parcel arrived at destination branch");
	}

	@GetMapping("/{trackingId}")
	public ParcelResponse getParcel(@PathVariable String trackingId) {
		return parcelService.getParcelByTrackingId(trackingId);
	}

	/*
	 * @PostMapping("/status-update") public ResponseEntity<String>
	 * updateParcelStatus(
	 * 
	 * @RequestBody ParcelStatusUpdateRequest request) {
	 * 
	 * parcelService.updateParcelStatus(request);
	 * 
	 * return ResponseEntity.ok("Parcel status updated successfully"); }
	 */

	@PostMapping("/status-update")
	public ResponseEntity<Void> updateParcelStatus(@RequestBody ParcelStatusUpdateRequest request) {

		parcelService.updateParcelStatus(request);

		return ResponseEntity.ok().build();
	}

	@GetMapping
	public List<Parcel> getParcels() {
		return parcelService.getAllParcels();
	}

	@PostMapping("/bulk")
	public List<ParcelSummaryDTO> getParcelsByIds(@RequestBody List<Long> ids) {
		return parcelService.getParcelsByIds(ids);
	}

	@GetMapping("/getById/{id}")
	public Parcel getParcel(@PathVariable Long id) {
		return parcelService.getParcelById(id);
	}

	// Bulk operations
	/*
	 * @PostMapping("/dispatch/bulk") public ResponseEntity<String>
	 * dispatchParcelBulk(
	 * 
	 * @RequestBody DispatchBulkRequestDTO request) {
	 * 
	 * parcelService.dispatchParcelBulk(request);
	 * 
	 * return ResponseEntity.ok( "Bulk parcel dispatch completed successfully"); }
	 */

	@PostMapping("/dispatch/bulk")
	public ResponseEntity<Map<String, String>> dispatchParcelBulk(@RequestBody DispatchBulkRequestDTO request) {

		parcelService.dispatchParcelBulk(request);

		Map<String, String> response = new HashMap<>();

		response.put("message", "Bulk parcel dispatch completed successfully");

		return ResponseEntity.ok(response);
	}

	/*
	 * @GetMapping("/ready-for-dispatch") public List<Parcel>
	 * getReadyForDispatchParcels() {
	 * 
	 * return parcelService .getReadyForDispatchParcels(); }
	 */
	@GetMapping("/ready-for-dispatch/{branchId}")
	public List<Parcel> getReadyForDispatchParcels(@PathVariable Long branchId) {

		return parcelService.getReadyForDispatchParcels(branchId);
	}

	@GetMapping("/region/booked/{regionalId}")
	public List<Parcel> getRegionalBookedParcels(@PathVariable Long regionalId) {

		return parcelService.getRegionalBookedParcels(regionalId);
	}

	@PostMapping("/arrive/bulk")
	public ResponseEntity<String> arriveParcelsBulk(@RequestBody BulkArriveRequestDTO request) {

		parcelService.arriveParcelsBulk(request);

		return ResponseEntity.ok("Parcels arrived successfully");
	}

	@PostMapping("/move-to-region/bulk")
	public ResponseEntity<String> moveToRegionBulk(@RequestBody DispatchToDestinationBulkRequestDTO request) {

		parcelService.dispatchToDestinationRegionalBulk(request);

		return ResponseEntity.ok("Parcels moved to destination regional office successfully");
	}

	@PostMapping("/arrive-destination/bulk")
	public ResponseEntity<String> arriveDestinationBulk(@RequestBody ArriveDestinationBulkDTO request) {

		parcelService.markArrivedDestinationRegionalBulk(request);

		return ResponseEntity.ok("Parcels arrived at destination regional office");
	}

	@GetMapping("/region/ready-for-destination/{regionalId}")
	public ResponseEntity<List<Parcel>> getReadyForDestinationParcels(@PathVariable Long regionalId) {

		List<Parcel> parcels = parcelService.getReadyForDestinationParcels(regionalId);

		return ResponseEntity.ok(parcels);
	}

	@GetMapping("/region/arrived/{regionalId}")
	public ResponseEntity<List<Parcel>> getArrivedDestinationParcels(@PathVariable Long regionalId) {

		List<Parcel> parcels = parcelService.getArrivedDestinationParcels(regionalId);

		return ResponseEntity.ok(parcels);
	}

	@GetMapping("/region/ready-for-branch/{regionalId}")
	public ResponseEntity<List<Parcel>> getReadyForBranchDispatch(@PathVariable Long regionalId) {

		List<Parcel> parcels = parcelService.getReadyForBranchDispatch(regionalId);

		return ResponseEntity.ok(parcels);
	}

	@PostMapping("/dispatch-to-branch/bulk")
	public ResponseEntity<String> dispatchToBranchBulk(@RequestBody DispatchToBranchBulkRequestDTO request) {

		parcelService.dispatchToDestinationBranchBulk(request);

		return ResponseEntity.ok("Parcels dispatched to destination branch");
	}

	@GetMapping("/branch/arrived/{branchId}")
	public ResponseEntity<List<Parcel>> getArrivedBranchParcels(@PathVariable Long branchId) {

		List<Parcel> parcels = parcelService.getArrivedBranchParcels(branchId);

		return ResponseEntity.ok(parcels);
	}

	@PostMapping("/move-to-branch/bulk")
	public ResponseEntity<String> moveToBranchBulk(@RequestBody MoveToBranchBulkRequestDTO request) {

		parcelService.moveToDestinationBranchBulk(request);

		return ResponseEntity.ok("Parcels arrived at branch");
	}

	@GetMapping("/branch/ready-for-delivery/{branchId}")
	public ResponseEntity<List<Parcel>> getReadyForDeliveryParcels(@PathVariable Long branchId) {

		List<Parcel> parcels = parcelService.getReadyForDeliveryParcels(branchId);

		return ResponseEntity.ok(parcels);
	}

	/*
	 * @PostMapping("/out-for-delivery/bulk") public ResponseEntity<String>
	 * outForDeliveryBulk(
	 * 
	 * @RequestBody OutForDeliveryBulkRequestDTO request) {
	 * 
	 * parcelService .markOutForDeliveryBulk( request );
	 * 
	 * return ResponseEntity.ok( "Parcels marked out for delivery" ); }
	 */

	@PostMapping("/out-for-delivery/bulk")
	public ResponseEntity<String> outForDeliveryBulk(@RequestBody OutForDeliveryBulkRequestDTO request) {

		parcelService.markOutForDeliveryBulk(request);

		return ResponseEntity.ok("Parcels loaded to vehicle successfully");
	}

	@PostMapping("/deliver/bulk")
	public ResponseEntity<String> deliverBulk(@RequestBody DeliverParcelBulkRequestDTO request) {

		parcelService.deliverParcelBulk(request);

		return ResponseEntity.ok("Parcels delivered successfully");
	}

	@GetMapping("/branch/out-for-delivery/{branchId}")
	public ResponseEntity<List<Parcel>> getOutForDeliveryParcels(@PathVariable Long branchId) {

		List<Parcel> parcels = parcelService.getOutForDeliveryParcels(branchId);

		return ResponseEntity.ok(parcels);
	}

	@GetMapping("/branch/door-delivery/{branchId}")
	public ResponseEntity<List<Parcel>> getDoorDeliveryParcels(@PathVariable Long branchId) {

		List<Parcel> parcels = parcelService.getDoorDeliveryParcels(branchId);

		return ResponseEntity.ok(parcels);
	}

	// =====================================================
	// 📊 MYREGIONAL DASHBOARD COUNTS
	// =====================================================

	@GetMapping("/dashboard/regional/{regionalId}")
	public RegionalDashboardCountDTO getRegionalDashboardCounts(@PathVariable Long regionalId) {

		RegionalDashboardCountDTO dto = new RegionalDashboardCountDTO();

		dto.setBookedCount(parcelService.getRegionalBookedParcelCount(regionalId));

		dto.setReadyForDestinationCount(parcelService.getReadyForDestinationCount(regionalId));

		dto.setArrivedCount(parcelService.getArrivedDestinationCount(regionalId));

		dto.setReadyForBranchCount(parcelService.getReadyForBranchDispatchCount(regionalId));

		return dto;
	}
	
	// ==========================================
	// 📊 MY BRANCH DASHBOARD COUNTS
	// ==========================================
	@GetMapping("/dashboard/branch/{branchId}")
	public ResponseEntity<BranchDashboardCountDTO> getBranchDashboardCounts(
	        @PathVariable Long branchId) {

	    BranchDashboardCountDTO dto =
	            new BranchDashboardCountDTO();

	    dto.setBookedCount(
	            parcelService.getBookedParcelCount(
	                    branchId
	            )
	    );

	    dto.setArrivedCount(
	            parcelService.getArrivedParcelCount(
	                    branchId
	            )
	    );

	    dto.setReadyForDeliveryCount(
	            parcelService.getReadyForDeliveryCount(
	                    branchId
	            )
	    );

	    dto.setOutForDeliveryCount(
	            parcelService.getOutForDeliveryCount(
	                    branchId
	            )
	    );

	    dto.setDoorDeliveryCount(
	            parcelService.getDoorDeliveryCount(
	                    branchId
	            )
	    );

	    return ResponseEntity.ok(dto);
	}
	
	@GetMapping("/details/{id}")
	public ResponseEntity<ParcelDetailsDTO>
	getParcelDetails(
	        @PathVariable Long id) {

	    return ResponseEntity.ok(
	            parcelService.getParcelDetails(id)
	    );
	}

}
