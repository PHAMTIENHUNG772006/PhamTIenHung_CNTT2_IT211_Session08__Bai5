package com.re.session8.service;

import com.re.session8.model.dto.request.PlaceOrderRequest;

public interface PlaceOrderService {

    String placeOrder(
            PlaceOrderRequest request
    );
}