package com.logistics.parcel.service;

import java.util.List;

import com.logistics.parcel.dto.ArriveDestinationBranchDTO;
import com.logistics.parcel.dto.ArriveDestinationBulkDTO;
import com.logistics.parcel.dto.ArriveDestinationDTO;
import com.logistics.parcel.dto.ArriveRequestDTO;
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
import com.logistics.parcel.entity.Parcel;

public interface ParcelService {

	// 2. BOOKING FLOW
	ParcelResponseDTO bookParcel(ParcelRequestDTO request);

	ParcelResponse getParcelByTrackingId(String trackingId);

	void updateParcelStatus(ParcelStatusUpdateRequest request);

	List<Parcel> getAllParcels();

	List<ParcelSummaryDTO> getParcelsByIds(List<Long> ids);

	Parcel getParcelById(Long id);
	
	
	ParcelDetailsDTO getParcelDetails(Long parcelId);

	// 3. BRANCH → REGIONAL FLOW
	void dispatchParcel(DispatchRequestDTO request);

	void markArrivedRegional(ArriveRequestDTO request);

	void dispatchParcelBulk(DispatchBulkRequestDTO request);

	void arriveParcelsBulk(BulkArriveRequestDTO request);

	List<Parcel> getReadyForDispatchParcels(Long branchId);

	List<Parcel> getRegionalBookedParcels(Long regionalId);

	// 4. REGIONAL → DESTINATION REGIONAL FLOW
	void dispatchToDestinationRegional(DispatchToDestinationRequestDTO request);

	void markArrivedDestinationRegional(ArriveDestinationDTO request);

	void dispatchToDestinationRegionalBulk(DispatchToDestinationBulkRequestDTO request);

	void markArrivedDestinationRegionalBulk(ArriveDestinationBulkDTO request);

	List<Parcel> getReadyForDestinationParcels(Long regionalId);

	List<Parcel> getArrivedDestinationParcels(Long regionalId);

	// 5. DESTINATION REGIONAL → BRANCH FLOW
	void dispatchToDestinationBranch(DispatchToBranchRequestDTO request);

	void markArrivedDestinationBranch(ArriveDestinationBranchDTO request);

	void moveToDestinationBranch(MoveToBranchRequestDTO request);

	void dispatchToDestinationBranchBulk(DispatchToBranchBulkRequestDTO request);

	void moveToDestinationBranchBulk(MoveToBranchBulkRequestDTO request);

	List<Parcel> getReadyForBranchDispatch(Long regionalId);

	List<Parcel> getArrivedBranchParcels(Long branchId);

	// 6. DELIVERY FLOW
	void markOutForDelivery(OutForDeliveryRequestDTO request);

	void deliverParcel(DeliverParcelRequestDTO request);

	void markOutForDeliveryBulk(OutForDeliveryBulkRequestDTO request);

	void deliverParcelBulk(DeliverParcelBulkRequestDTO request);

	List<Parcel> getReadyForDeliveryParcels(Long branchId);

	List<Parcel> getOutForDeliveryParcels(Long branchId);

	List<Parcel> getDoorDeliveryParcels(Long branchId);

	// =============================
	// MYREGIONAL DASHBOARD COUNTS
	// =============================

	long getRegionalBookedParcelCount(Long regionalId);

	long getReadyForDestinationCount(Long regionalId);

	long getArrivedDestinationCount(Long regionalId);

	long getReadyForBranchDispatchCount(Long regionalId);
	
	// =============================
	// MYBRANCH DASHBOARD COUNTS
	// =============================

	long getBookedParcelCount(Long branchId);

	long getArrivedParcelCount(Long branchId);

	long getShiftToRegionalCount(Long branchId);

	long getReadyForDeliveryCount(Long branchId);

	long getOutForDeliveryCount(Long branchId);

	long getDoorDeliveryCount(Long branchId);

}
