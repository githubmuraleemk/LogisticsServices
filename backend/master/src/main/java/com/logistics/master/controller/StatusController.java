package com.logistics.master.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.logistics.master.dto.request.StatusRequestDTO;
import com.logistics.master.dto.response.StatusResponseDTO;
import com.logistics.master.service.StatusService;

@RestController
@RequestMapping("/api/v1/master/status")
@CrossOrigin
public class StatusController {

    private final StatusService service;

    public StatusController(StatusService service) {
        this.service = service;
    }

    @PostMapping
    public StatusResponseDTO create(@Valid @RequestBody StatusRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public StatusResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<StatusResponseDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public StatusResponseDTO update(@PathVariable Long id,
                                   @Valid @RequestBody StatusRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ✅ Dropdown API
    @GetMapping("/dropdown")
    public List<StatusResponseDTO> getActiveByType(@RequestParam String type) {
        return service.getActiveByType(type);
    }
    
    @GetMapping("/code/{statusCode}")
    public ResponseEntity<StatusResponseDTO> getByCode(
            @PathVariable String statusCode) {

        return ResponseEntity.ok(service.getByCode(statusCode));
    }
}
