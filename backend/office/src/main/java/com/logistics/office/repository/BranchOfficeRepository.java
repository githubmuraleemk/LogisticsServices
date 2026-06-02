package com.logistics.office.repository;

import com.logistics.office.dto.response.BranchDropdownResponse;
import com.logistics.office.entity.BranchOffice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



public interface BranchOfficeRepository extends JpaRepository<BranchOffice, Long> {

    boolean existsByBranchCode(String branchCode);

    List<BranchOffice> findByRegionalOffice_RegionalId(Long regionalId);

    List<BranchOffice> findByCityAndStatus(String city, String status);
    
    @Query("""
    	    SELECT b FROM BranchOffice b
    	    WHERE b.regionalOffice.regionalId = :regionalId
    	      AND (:city IS NULL OR b.city = :city)
    	      AND (:status IS NULL OR b.status = :status)
    	""")
    	List<BranchOffice> filterBranches(
    	        @Param("regionalId") Long regionalId,
    	        @Param("city") String city,
    	        @Param("status") String status
    	);
    
    @Query("""
    	    SELECT new com.logistics.office.dto.response.BranchDropdownResponse(
    	        b.branchId,
    	        b.branchName
    	    )
    	    FROM BranchOffice b
    	    WHERE b.regionalOffice.regionalId = :regionalId
    	      AND b.status = 'ACTIVE'
    	    ORDER BY b.branchName ASC
    	""")
    	List<BranchDropdownResponse> findDropdownByRegionalId(@Param("regionalId") Long regionalId);
}
