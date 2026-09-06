package com.phamphu.saas.controller.customer;

import com.phamphu.saas.dto.response.CustomerDTO;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.ICustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "Customers", description = "APIs quản lý khách hàng")
public class CustomerController {

    private final ICustomerService customerService;


    @GetMapping("/customer")
    @Operation(summary = "Lấy lên danh sách khách hàng ứng với cửa hàng hiện tại")
    public ResponseData<List<CustomerDTO>> getListCustomer(@AuthenticationPrincipal CustomUserDetails customUserDetails){
        List<CustomerDTO> customerDTOList = customerService.getListCustomer(customUserDetails);
        return new ResponseData<>("Get list customer success", customerDTOList, HttpStatus.OK.value());

    }
}
