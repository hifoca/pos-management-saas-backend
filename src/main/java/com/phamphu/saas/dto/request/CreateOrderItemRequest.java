package com.phamphu.saas.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateOrderItemRequest {
    @NotNull(message = "Sản phẩm không được để trống")
    Long productId;

    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    @NotNull(message = "Số lượng không được để trống")
    Integer quantity;
}
