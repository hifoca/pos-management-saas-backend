package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.enums.UserRole;
import com.phamphu.saas.mapper.UserMapper;
import com.phamphu.saas.modal.User;
import com.phamphu.saas.repository.IUserRepository;
import com.phamphu.saas.service.interfaces.IUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final JwtService jwtService;

    private final IUserRepository userRepository;
    @Override
    public UserDTO getUserCurrent(String email) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent()){
            User user = userOptional.get();
            return UserMapper.toDTO(user);
        }else{
            throw new RuntimeException("User not found");

        }
    }

    @Override
    public List<UserDTO> getListCashier(CustomUserDetails customUserDetails) {
        List<UserDTO> userResponseList = new ArrayList<>();

        Set<String> stringRole = jwtService.getRoles(customUserDetails);

        if(stringRole.contains("ROLE_" + UserRole.STORE_MANAGER.toString())){
            List<User> userList = userRepository.findByStoreIdAndRoleName(customUserDetails.getUser().getStore().getId(), UserRole.BRANCH_CASHIER.toString());
            for (User user: userList){
                    userResponseList.add(UserMapper.toDTO(user));
            }
        }else{
            List<User> userList = userRepository.findByBranchIdAndRoleName(customUserDetails.getUser().getBranch().getId(), UserRole.BRANCH_CASHIER.toString());
            for (User user: userList){
                    userResponseList.add(UserMapper.toDTO(user));
            }

        }
        return userResponseList;



    }


}
