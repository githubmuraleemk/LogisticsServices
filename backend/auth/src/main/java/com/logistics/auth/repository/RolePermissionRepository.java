package com.logistics.auth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.logistics.auth.entity.RolePermission;

public interface RolePermissionRepository extends JpaRepository<RolePermission, Integer> {

    List<RolePermission> findByRoleRoleId(Integer roleId);
    
    @Query("""
    	    SELECT p.permissionName
    	    FROM RolePermission rp
    	    JOIN rp.permission p
    	    WHERE rp.role.roleId = :roleId
    	""")
    	List<String> findPermissionsByRoleId(Integer roleId);
}
