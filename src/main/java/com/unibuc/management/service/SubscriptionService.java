package com.unibuc.management.service;

import com.unibuc.management.entity.Subscription;

import java.util.List;
import java.util.Optional;

public interface SubscriptionService {

    Subscription createSubscription(Long userId, Long categoryId, Long paymentMethodId, Subscription subscription);

    Optional<Subscription> getSubscriptionById(Long id);

    List<Subscription> getAllSubscriptions();

    List<Subscription> getSubscriptionsByUserId(Long userId);

    List<Subscription> getUpcomingRenewals(Long userId);

    Subscription updateSubscription(Long id, Long categoryId, Long paymentMethodId, Subscription subscription);

    void deleteSubscription(Long id);
}

