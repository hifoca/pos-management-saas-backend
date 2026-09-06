package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.service.impl.CustomUserDetails;

import java.util.List;

public interface IUserService {

    UserDTO getUserCurrent(String email);
    List<UserDTO> getListCashier(CustomUserDetails customUserDetails);

}
