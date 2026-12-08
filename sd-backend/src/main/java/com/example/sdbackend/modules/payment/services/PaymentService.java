package com.example.sdbackend.modules.payment.services;

import com.example.sdbackend.modules.payment.dto.request.InitPaymentRequest;
import com.example.sdbackend.modules.payment.dto.response.InitPaymentResponse;

public interface PaymentService {

    InitPaymentResponse initPayment(InitPaymentRequest request);

}

