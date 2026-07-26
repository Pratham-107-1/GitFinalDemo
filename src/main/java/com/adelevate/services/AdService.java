package com.adelevate.services;

import com.adelevate.dtos.ads.AdRequestDto;
import com.adelevate.dtos.ads.AdResponseDto;
import java.util.List;

public interface AdService {
    AdResponseDto createAd(AdRequestDto dto);
    AdResponseDto getAdById(Long id);
    List<AdResponseDto> getAllAds();
    AdResponseDto updateAd(Long id, AdRequestDto dto);
    void deleteAd(Long id);
}
