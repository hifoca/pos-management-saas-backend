package com.phamphu.saas.service.interfaces;


import com.phamphu.saas.dto.request.IpnRequest;
import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.StorePaymentConfig;

public interface IOrderCheckoutPaymentService {
    CheckoutResponse createQrPayment(Order order, StorePaymentConfig storePaymentConfig);


    ResponseData<?> confirmPayment(String secretKey, IpnRequest IpnRequest);
}
