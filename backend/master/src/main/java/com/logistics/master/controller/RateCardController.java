package com.logistics.master.controller;

import com.logistics.master.dto.RateCardDTO;
import com.logistics.master.entity.RateCard;
import com.logistics.master.service.RateCardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/master/rate-cards")
@CrossOrigin
public class RateCardController {

    private final RateCardService service;

    public RateCardController(RateCardService service) {
        this.service = service;
    }

    @PostMapping
    public RateCardDTO create(@RequestBody RateCardDTO dto) {
        RateCard saved = service.create(mapToEntity(dto));
        return mapToDTO(saved);
    }

    @GetMapping
    public List<RateCardDTO> getAll() {
        return service.getAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    
 // 🔹 GET BY ID
    @GetMapping("/{id}")
    public RateCardDTO getById(@PathVariable Long id) {
        return mapToDTO(service.getById(id));
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public RateCardDTO update(@PathVariable Long id, @RequestBody RateCardDTO dto) {
        RateCard updated = service.update(id, mapToEntity(dto));
        return mapToDTO(updated);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    private RateCard mapToEntity(RateCardDTO dto) {
        RateCard r = new RateCard();
        r.setRateId(dto.getRateId());
        r.setArticleId(dto.getArticleId());
        r.setFromZoneId(dto.getFromZoneId());
        r.setToZoneId(dto.getToZoneId());
        r.setSlabId(dto.getSlabId());
        r.setBasePrice(dto.getBasePrice());
        r.setPerKgPrice(dto.getPerKgPrice());
        r.setEffectiveFrom(dto.getEffectiveFrom());
        r.setEffectiveTo(dto.getEffectiveTo());
        r.setStatus(dto.getStatus());
        return r;
    }

    private RateCardDTO mapToDTO(RateCard r) {
        RateCardDTO dto = new RateCardDTO();
        dto.setRateId(r.getRateId());
        dto.setArticleId(r.getArticleId());
        dto.setFromZoneId(r.getFromZoneId());
        dto.setToZoneId(r.getToZoneId());
        dto.setSlabId(r.getSlabId());
        dto.setBasePrice(r.getBasePrice());
        dto.setPerKgPrice(r.getPerKgPrice());
        dto.setEffectiveFrom(r.getEffectiveFrom());
        dto.setEffectiveTo(r.getEffectiveTo());
        dto.setStatus(r.getStatus());
        return dto;
    }
}
