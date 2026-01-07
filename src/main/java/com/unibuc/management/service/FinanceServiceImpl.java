package com.unibuc.management.service;

import com.unibuc.management.entity.Subscription;
import com.unibuc.management.entity.User;
import com.unibuc.management.enums.BillingFrequency;
import com.unibuc.management.repository.SubscriptionRepository;
import com.unibuc.management.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class FinanceServiceImpl implements FinanceService {

    private final UserRepository userRepository;
    private final SubscriptionRepository subscriptionRepository;

    public FinanceServiceImpl(UserRepository userRepository,
                              SubscriptionRepository subscriptionRepository) {
        this.userRepository = userRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    @Override
    public BigDecimal calculateDisposableIncome(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

        BigDecimal monthlyIncome = user.getMonthlyIncome();
        BigDecimal totalMonthlySubscriptionCost = calculateTotalMonthlySubscriptionCost(userId);

        return monthlyIncome.subtract(totalMonthlySubscriptionCost);
    }

    @Override
    public BigDecimal calculateTotalMonthlySubscriptionCost(Long userId) {
        List<Subscription> subscriptions = subscriptionRepository.findByUserId(userId);

        return subscriptions.stream()
                .map(this::getMonthlyPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public List<Subscription> getUpcomingRenewals(Long userId) {
        return subscriptionRepository.findUpcomingRenewals(userId);
    }

    private BigDecimal getMonthlyPrice(Subscription subscription) {
        if (subscription.getBillingFrequency() == BillingFrequency.MONTHLY) {
            return subscription.getPrice();
        } else {
            return subscription.getPrice().divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
        }
    }
}

