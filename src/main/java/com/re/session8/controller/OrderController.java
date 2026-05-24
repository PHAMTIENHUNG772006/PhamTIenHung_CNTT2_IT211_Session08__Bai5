package com.re.session8.controller;


import com.re.session8.model.dto.request.PlaceOrderRequest;
import com.re.session8.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {

    private final PlaceOrderService
            placeOrderService;

    @PostMapping("/place")
    public String placeOrder(

            @RequestHeader("X-User")
            String username,

            @Valid
            @RequestBody
            PlaceOrderRequest request
    ) {

        return placeOrderService
                .placeOrder(request);
    }
}
