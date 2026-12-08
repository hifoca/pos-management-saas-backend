package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.internal.PreparedOrder;
import com.phamphu.saas.dto.response.OrderItemDTO;
import com.phamphu.saas.dto.response.PaymentResultResponse;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.mapper.OrderItemMapper;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.OrderItem;
import com.phamphu.saas.repository.IOrderItemRepository;
import com.phamphu.saas.service.interfaces.IOrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemService implements IOrderItemService {
    private final IOrderItemRepository orderItemRepository;

    @Override
    public void addOrderItems(Order order, PreparedOrder preparedOrder) {
        List<OrderItem> items = preparedOrder.getItems().stream()
                .map(i -> OrderItem.builder()
                        .order(order)
                        .product(i.getProduct())
                        .price(i.getUnitPrice())
                        .quantity(i.getQuantity())
                        .build())
                .toList();

        orderItemRepository.saveAll(items);



    }

    @Override
    public PaymentResultResponse getInvoiceDetails(Order order) {
        return PaymentResultResponse.builder()
                .invoiceNumber(order.getInvoiceNumber())
                .subtotalAmount(order.getSubtotalAmount())
                .totalAmount(order.getTotalAmount())
                .pointsUsed(order.getPointsUsed())
                .items(getOrderItemByOrderId(order.getId()))
                .build();
    }


    private List<OrderItemDTO> getOrderItemByOrderId(Long orderId) {

        List<OrderItem> orderItems =  orderItemRepository.findByOrderId(orderId);
        List<OrderItemDTO> orderItemDTOList = new ArrayList<>();
        for (OrderItem orderItem: orderItems){
            orderItemDTOList.add(OrderItemMapper.toDTO(orderItem));

        }
        return orderItemDTOList;

    }




}
