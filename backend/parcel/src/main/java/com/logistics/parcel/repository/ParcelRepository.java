package com.logistics.parcel.repository;

import com.logistics.parcel.entity.Parcel;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ParcelRepository extends JpaRepository<Parcel, Long> {

	// A. Generic
	Optional<Parcel> findByTrackingNumber(String trackingNumber);

	List<Parcel> findByBookingBranchId(Long branchId);

	List<Parcel> findByStatusId(Long statusId);

	// B. Branch → Regional
	List<Parcel> findByBookingBranchIdAndStatusId(Long bookingBranchId, Long statusId);

	List<Parcel> findByBookingRegionalIdAndStatusId(Long bookingRegionalId, Long statusId);

	// C. Regional → Regional
	List<Parcel> findByDestinationRegionIdAndStatusId(Long destinationRegionId, Long statusId);

	// D. Branch Delivery
	List<Parcel> findByDestinationBranchIdAndStatusId(Long destinationBranchId, Long statusId);

	List<Parcel> findByDestinationBranchIdAndStatusIdAndDeliveryType(Long destinationBranchId, Long statusId,
			String deliveryType);

	List<Parcel> findByDestinationBranchIdAndDeliveryTypeAndStatusIdIn(Long branchId, String deliveryType,
			List<Long> statusIds);

	// =============================
	// DASHBOARD COUNT METHODS
	// =============================
	
	// ---------- MyRegional ----------

	// Booked Parcels
	long countByBookingRegionalIdAndStatusId(Long bookingRegionalId, Long statusId);

	//Arrived / Ready Regional Parcels
	long countByDestinationRegionIdAndStatusId(Long destinationRegionId, Long statusId);

	// ---------- MyBranch ----------

	// Booked / Shift To Regional
	long countByBookingBranchIdAndStatusId(Long bookingBranchId, Long statusId);

	// Arrived Parcels
	long countByDestinationBranchIdAndStatusId(Long destinationBranchId, Long statusId);

	// Ready For Delivery / Out For Delivery
	long countByDestinationBranchIdAndStatusIdAndDeliveryType(Long destinationBranchId, Long statusId,
			String deliveryType);

	// Door Delivery Status
	long countByDestinationBranchIdAndDeliveryTypeAndStatusIdIn(Long destinationBranchId, String deliveryType,
			List<Long> statusIds);

	/*
	 * List<Parcel> getReadyForBranchDispatch( Long regionalId );
	 * 
	 * List<Parcel> findByDestinationRegionIdAndStatusId( Long destinationRegionId,
	 * Long statusId );
	 * 
	 * 
	 * 
	 * @Query(""" SELECT p FROM Parcel p WHERE p.statusId IS NULL OR p.statusId =
	 * :statusId """) List<Parcel> findEligibleForDispatch( Long statusId);
	 */

}
