package com.phamphu.saas.service.impl;

import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.modal.Role;
import com.phamphu.saas.repository.IRoleRepository;
import com.phamphu.saas.service.interfaces.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleService implements IRoleService {

    private final IRoleRepository roleRepository;


    @Override
    public Role getRoleByName(String name) {
      Optional<Role> role =  roleRepository.findByName(name);
      if(role.isEmpty()){
          throw new ResourceNotFound( "Role not found: " + name);

      }
      return role.get();

    }
}
