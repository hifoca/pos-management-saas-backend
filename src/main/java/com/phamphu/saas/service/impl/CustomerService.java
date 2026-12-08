package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.CustomerDTO;
import com.phamphu.saas.exception.InValidException;
import com.phamphu.saas.mapper.CustomerMapper;
import com.phamphu.saas.modal.Customer;
import com.phamphu.saas.repository.ICustomerRepository;
import com.phamphu.saas.service.interfaces.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final ICustomerRepository customerRepository;

    @Override
    public List<CustomerDTO> getListCustomer(String phone, Integer limit, CustomUserDetails customUserDetails) {
        if (limit <= 0) {
            throw new InValidException("Limit must be greater than 0");
        }

        if (phone != null && phone.isBlank()) {
            phone = null;
        }

        Long storeId = customUserDetails.getUser().getStore().getId();
        Pageable pageable = PageRequest.of(0, limit);
        List<Customer> customerList = customerRepository.searchByStoreIdAndPhone(storeId, phone, pageable);

        return customerList.stream()
                .map(CustomerMapper::toDTO)
                .toList();
    }

    @Override
    public void redeemCustomerPoints(Long customerId, int point) {
        customerRepository.redeemCustomerPoints(customerId, point);


    }
}
