package com.logistics.auth.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.auth.entity.Permission;
import com.logistics.auth.entity.Role;
import com.logistics.auth.entity.RolePermission;
import com.logistics.auth.repository.PermissionRepository;
import com.logistics.auth.repository.RolePermissionRepository;
import com.logistics.auth.repository.RoleRepository;

@Service
public class RolePermissionService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;

    public RolePermissionService(RoleRepository roleRepository,
                                 PermissionRepository permissionRepository,
                                 RolePermissionRepository rolePermissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.rolePermissionRepository = rolePermissionRepository;
    }

    public RolePermission assignPermission(Integer roleId, Integer permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Permission not found"));

        RolePermission rp = new RolePermission();
        rp.setRole(role);
        rp.setPermission(permission);

        return rolePermissionRepository.save(rp);
    }

    public List<RolePermission> getPermissionsByRole(Integer roleId) {
        return rolePermissionRepository.findByRoleRoleId(roleId);
    }
}