package com.adelevate.entities;

import com.adelevate.enums.SubscriptionPlanType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "SubscriptionPlan")
@Getter @Setter
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private SubscriptionPlanType planName;  // PLATINUM, GOLD, SILVER

    @Column(nullable = false)
    private Integer duration; // in days

    @Column(nullable = false)
    private Double price;

    // Optional: store priority explicitly if you want DB sorting
    @Column(nullable = false)
    private Integer priorityLevel; // Platinum > Gold > Silver
}