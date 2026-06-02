package com.logistics.auth.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.auth.entity.RolePermission;
import com.logistics.auth.service.RolePermissionService;

@RestController
@RequestMapping("/role-permissions")
public class RolePermissionController {

    private final RolePermissionService service;

    public RolePermissionController(RolePermissionService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public RolePermission assignPermission(@RequestParam Integer roleId,
                                           @RequestParam Integer permissionId) {
        return service.assignPermission(roleId, permissionId);
    }

    @GetMapping("/{roleId}")
    public List<RolePermission> getPermissionsByRole(@PathVariable Integer roleId) {
        return service.getPermissionsByRole(roleId);
    }
}
