package com.unibuc.management.service;

import com.unibuc.management.entity.Subscription;

import java.math.BigDecimal;
import java.util.List;

public interface FinanceService {

    BigDecimal calculateDisposableIncome(Long userId);

    BigDecimal calculateTotalMonthlySubscriptionCost(Long userId);

    List<Subscription> getUpcomingRenewals(Long userId);
}

