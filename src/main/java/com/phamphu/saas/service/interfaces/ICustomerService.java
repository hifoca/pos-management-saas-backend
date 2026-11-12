package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.CustomerDTO;
import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.service.impl.CustomUserDetails;

import java.util.List;

public interface ICustomerService {
    List<CustomerDTO> getListCustomer(String phone, Integer limit, CustomUserDetails customUserDetails);
    void redeemCustomerPoints(Long customerId, int point);
}
