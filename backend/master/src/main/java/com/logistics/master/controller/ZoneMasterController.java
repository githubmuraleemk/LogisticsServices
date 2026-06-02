package com.logistics.master.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.logistics.master.dto.ZoneMasterDTO;
import com.logistics.master.service.ZoneMasterService;

@RestController
@RequestMapping("/api/v1/master/zone-master")
@CrossOrigin
public class ZoneMasterController {

    private final ZoneMasterService service;

    public ZoneMasterController(ZoneMasterService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ZoneMasterDTO> create(@RequestBody ZoneMasterDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<ZoneMasterDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ZoneMasterDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ZoneMasterDTO> update(@PathVariable Long id,
                                                @RequestBody ZoneMasterDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Zone deleted successfully");
    }
}
