package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.OrderItemDTO;
import com.phamphu.saas.modal.OrderItem;

public class OrderItemMapper {

    public static OrderItemDTO toDTO(OrderItem orderItem){
        return OrderItemDTO.builder()
                .productName(orderItem.getProduct().getName())
                .quantity(orderItem.getQuantity())
                .price(orderItem.getPrice())
                .build();
    }
}
