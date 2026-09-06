package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.CustomerDTO;
import com.phamphu.saas.modal.Customer;

public class CustomerMapper {

    public static CustomerDTO toDTO(Customer customer){
        return CustomerDTO.builder()
                .id(customer.getId())
                .email(customer.getEmail())
                .fullName(customer.getFullName())
                .phone(customer.getPhone())
                .points(customer.getPoints())
                .build();
    }
}
