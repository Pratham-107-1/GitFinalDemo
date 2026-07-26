package com.adelevate.repositories;

import com.adelevate.entities.SubscriptionPlan;
import com.adelevate.enums.SubscriptionPlanType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlan, Long> {

    // Find plan by enum name (PLATINUM, GOLD, SILVER)
    Optional<SubscriptionPlan> findByPlanName(SubscriptionPlanType planName);

    // Optional: find by priority level (for sorting or filtering)
    Optional<SubscriptionPlan> findByPriorityLevel(Integer priorityLevel);
}
