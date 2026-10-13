package com.phamphu.saas.dto.request;

import com.phamphu.saas.enums.PaymentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class CreateOrderRequest {
    Long customerId;

    @NotEmpty(message = "Đơn hàng phải có ít nhất một sản phẩm")
    List<CreateOrderItemRequest> items;

    @Min(value = 0, message = "Điểm cần lớn hơn hoặc bằng 0")
    Integer pointsUsed;

    @NotNull(message = "Phương thức thanh toán không được để trống")
    PaymentType paymentType;
}
