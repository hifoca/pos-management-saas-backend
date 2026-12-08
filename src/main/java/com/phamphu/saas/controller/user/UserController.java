package com.phamphu.saas.controller.user;

import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @GetMapping("/profile")
    public ResponseData<UserDTO> getUserProfile(@AuthenticationPrincipal UserDetails userDetails){
       UserDTO userResponse = userService.getUserCurrent(userDetails.getUsername());
       return new ResponseData<>("Get user profile success", userResponse, HttpStatus.OK.value());


    }

    @GetMapping("/cashiers")
    @PreAuthorize("hasAnyAuthority('ROLE_BRANCH_MANAGER', 'ROLE_OWNER')")
    public ResponseData<List<UserDTO>> getListCashier(@AuthenticationPrincipal CustomUserDetails customUserDetails){
        List<UserDTO> userDTOList = userService.getListCashier(customUserDetails);
        return new ResponseData<>("Get list cashier success", userDTOList, HttpStatus.OK.value());
    }















    





}
