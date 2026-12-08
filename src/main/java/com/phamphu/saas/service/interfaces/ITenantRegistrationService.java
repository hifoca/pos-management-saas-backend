package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.TenantRegistrationRequest;
import com.phamphu.saas.dto.response.UserDTO;

public interface ITenantRegistrationService {
    UserDTO registerTenant(TenantRegistrationRequest request);
}
