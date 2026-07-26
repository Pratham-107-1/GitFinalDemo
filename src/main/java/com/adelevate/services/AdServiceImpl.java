package com.adelevate.services;

import com.adelevate.dtos.ads.AdRequestDto;
import com.adelevate.dtos.ads.AdResponseDto;
import com.adelevate.entities.*;
import com.adelevate.enums.AdCategory;
import com.adelevate.enums.AdStatus;
import com.adelevate.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdServiceImpl implements AdService {

    private final AdRepository adRepository;
    private final BusinessVendorRepository vendorRepository;
    private final SubscriptionPlanRepository planRepository;
    private final LocationRepository locationRepository;

    @Override
    public AdResponseDto createAd(AdRequestDto dto) {
        BusinessVendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
        SubscriptionPlan plan = planRepository.findById(dto.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));
        Location location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new RuntimeException("Location not found"));

        Ad ad = new Ad();
        ad.setTitle(dto.getTitle());
        ad.setDescription(dto.getDescription());
        ad.setProductImage(dto.getProductImage());
        ad.setCategory(AdCategory.valueOf(dto.getCategory()));
        ad.setStatus(AdStatus.ACTIVE);
        ad.setExpirationDate(dto.getExpirationDate());
        ad.setMinPrice(dto.getMinPrice());
        ad.setMaxPrice(dto.getMaxPrice());
        ad.setVendor(vendor);
        ad.setSubscriptionPlan(plan);
        ad.setLocation(location);

        adRepository.save(ad);
        return toDto(ad);
    }

    @Override
    public AdResponseDto getAdById(Long id) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));
        return toDto(ad);
    }

    @Override
    public List<AdResponseDto> getAllAds() {
        return adRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AdResponseDto updateAd(Long id, AdRequestDto dto) {
        Ad ad = adRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ad not found"));

        ad.setTitle(dto.getTitle());
        ad.setDescription(dto.getDescription());
        ad.setProductImage(dto.getProductImage());
        ad.setCategory(AdCategory.valueOf(dto.getCategory()));
        ad.setExpirationDate(dto.getExpirationDate());
        ad.setMinPrice(dto.getMinPrice());
        ad.setMaxPrice(dto.getMaxPrice());

        adRepository.save(ad);
        return toDto(ad);
    }

    @Override
    public void deleteAd(Long id) {
        adRepository.deleteById(id);
    }

    private AdResponseDto toDto(Ad ad) {
        AdResponseDto dto = new AdResponseDto();
        dto.setTitle(ad.getTitle());
        dto.setCategory(ad.getCategory().name());
        dto.setCity(ad.getLocation().getCity());
        dto.setProductImage(ad.getProductImage());
        dto.setPlanType(ad.getSubscriptionPlan().getPlanName().name());
        dto.setAverageRating(adRepository.findAverageRatingByAdId(ad.getAdId()));
        dto.setTotalReviews(adRepository.countRatingsByAdId(ad.getAdId()));
        dto.setPriceRange("₹" + ad.getMinPrice() + "–₹" + ad.getMaxPrice());
        return dto;
    }
}
