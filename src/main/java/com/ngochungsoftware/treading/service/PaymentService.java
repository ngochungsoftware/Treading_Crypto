package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.PaymentMethod;
import com.ngochungsoftware.treading.domain.PaymentOrderStatus;
import com.ngochungsoftware.treading.modal.PaymentOrder;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.response.PaymentResponse;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {

    PaymentOrder createOrder(User user, Long amount,
                             PaymentMethod paymentMethod);

    PaymentOrder getPaymentOrderById(Long id);

    Boolean ProceedPaymentOrder(PaymentOrder paymentOrder, String paymentId) throws RazorpayException;

    PaymentResponse createRazorpayPaymentLink(User user , Long amount,Long orderId) throws RazorpayException;

    PaymentResponse createStripePaymentLink(User user , Long amount, Long orderId) throws StripeException;

}
