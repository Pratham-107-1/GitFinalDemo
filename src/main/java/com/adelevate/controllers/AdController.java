package com.adelevate.controllers;

import com.adelevate.dtos.ads.AdRequestDto;
import com.adelevate.dtos.ads.AdResponseDto;
import com.adelevate.services.AdService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ads")
@RequiredArgsConstructor
public class AdController {

    private final AdService adService;

    @PostMapping
    public ResponseEntity<AdResponseDto> createAd(@RequestBody AdRequestDto dto) {
        return ResponseEntity.ok(adService.createAd(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdResponseDto> getAdById(@PathVariable Long id) {
        return ResponseEntity.ok(adService.getAdById(id));
    }

    @GetMapping
    public ResponseEntity<List<AdResponseDto>> getAllAds() {
        return ResponseEntity.ok(adService.getAllAds());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdResponseDto> updateAd(@PathVariable Long id, @RequestBody AdRequestDto dto) {
        return ResponseEntity.ok(adService.updateAd(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        adService.deleteAd(id);
        return ResponseEntity.noContent().build();
    }
}
