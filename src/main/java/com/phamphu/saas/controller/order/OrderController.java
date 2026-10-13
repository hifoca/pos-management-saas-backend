package com.phamphu.saas.controller.order;


import com.phamphu.saas.dto.request.CreateOrderRequest;
import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.IOrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final IOrderService orderService;

    @PostMapping("")
    public ResponseData<CheckoutResponse> createOrder(@AuthenticationPrincipal CustomUserDetails customUserDetails, @Valid @RequestBody CreateOrderRequest orderRequest){
        CheckoutResponse checkoutResponse = orderService.createOrder(customUserDetails, orderRequest);
        return new ResponseData<>("Create order is success", checkoutResponse, HttpStatus.OK.value());
    }









}
