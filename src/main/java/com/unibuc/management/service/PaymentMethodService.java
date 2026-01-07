package com.unibuc.management.service;

import com.unibuc.management.entity.PaymentMethod;
import com.unibuc.management.enums.PaymentType;

import java.util.List;
import java.util.Optional;

public interface PaymentMethodService {

    PaymentMethod createPaymentMethod(Long userId, PaymentMethod paymentMethod);

    Optional<PaymentMethod> getPaymentMethodById(Long id);

    List<PaymentMethod> getAllPaymentMethods();

    List<PaymentMethod> getPaymentMethodsByUserId(Long userId);

    List<PaymentMethod> getPaymentMethodsByUserIdAndType(Long userId, PaymentType type);

    PaymentMethod updatePaymentMethod(Long id, PaymentMethod paymentMethod);

    void deletePaymentMethod(Long id);
}

