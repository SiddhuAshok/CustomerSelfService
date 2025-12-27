package com.examly.springapp.service;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Role;

public interface RoleService {
    Role addRole(Role role);

    List<Role> getAllRoles();

    Optional<Role> getRoleById(Long id);

    Role updateRole(Long id, Role role);

    void deleteRole(Long id);

    Page<Role> getAllRolesWithPagination(Pageable pageable);
}
   
    
