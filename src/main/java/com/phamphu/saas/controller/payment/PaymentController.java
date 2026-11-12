package com.phamphu.saas.controller.payment;

import com.phamphu.saas.dto.request.IpnRequest;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.service.impl.PaymentService;
import com.phamphu.saas.service.interfaces.IPaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/payment/webhooks")
@RequiredArgsConstructor
public class PaymentController {

    private final IPaymentService paymentService;

    @PostMapping("")
    public ResponseData<?> confirmWebhooks(@RequestHeader(value = "X-Secret-Key", defaultValue = "") String secretKey,
                          @RequestBody IpnRequest ipnRequest){

        return paymentService.confirmPayment(secretKey, ipnRequest);

    }






}
