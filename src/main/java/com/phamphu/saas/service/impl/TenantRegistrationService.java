package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.TenantRegistrationRequest;
import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.mapper.UserMapper;
import com.phamphu.saas.modal.Role;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.modal.User;
import com.phamphu.saas.modal.UserRole;
import com.phamphu.saas.repository.IRoleRepository;
import com.phamphu.saas.repository.IUserRepository;
import com.phamphu.saas.repository.IUserRoleRepository;
import com.phamphu.saas.service.interfaces.IRoleService;
import com.phamphu.saas.service.interfaces.ITenantRegistrationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TenantRegistrationService implements ITenantRegistrationService {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final IUserRoleRepository userRoleRepository;
    private final IRoleService roleService;


    @Override
    @Transactional
    public UserDTO registerTenant(TenantRegistrationRequest request) {
        User user = User.builder()
                .email(request.getEmail())
                .phone(request.getPhone())
                .fullName(request.getFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .verified(false)
                .build();
        User userSaved = userRepository.save(user);

        Role role = roleService.getRoleByName(com.phamphu.saas.enums.UserRole.OWNER.toString());

        UserRole userRole = UserRole.builder()
                .user(userSaved)
                .role(role)
                .build();

        Store store = Store.builder()
                .brand(request.getBrand())
                .description(request.getDescription())
                .contactEmail(request.getContactEmail())
                .contactPhone(request.getContactPhone())
                .businessRegistrationNumber(request.getBusinessRegistrationNumber())
                .storeType(request.getStoreType())
                .status(StoreStatus.PENDING)
                .storeOwner(userSaved)
                .build();

        /**Gửi email xác thực đến mail đăng ký tài khoản */

        return UserMapper.toDTO(userSaved);

    }
}
