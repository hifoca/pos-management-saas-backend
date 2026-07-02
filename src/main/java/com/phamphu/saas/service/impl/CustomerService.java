package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.CustomerDTO;
import com.phamphu.saas.mapper.CustomerMapper;
import com.phamphu.saas.modal.Customer;
import com.phamphu.saas.repository.ICustomerRepository;
import com.phamphu.saas.service.interfaces.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final ICustomerRepository customerRepository;

    @Override
    public List<CustomerDTO> getListCustomer(CustomUserDetails customUserDetails) {
        List<Customer> customerList = customerRepository.findByStoreId(customUserDetails.getUser().getStore().getId());
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        for (Customer customer: customerList){
            customerDTOList.add(CustomerMapper.toDTO(customer));

        }
        return customerDTOList;

    }
}
