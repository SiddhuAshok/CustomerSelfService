package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {
    UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping);
    List<UserRoleMapping> getAllUserRoleMappings();
    Optional<UserRoleMapping> getUserRoleMappingById(Long id);
    UserRoleMapping updateUserRoleMapping(Long id,UserRoleMapping userRoleMapping);
    void deleteUserRoleMapping(Long id);
    List<UserRoleMapping> getUserRoleMappingsByUserId(Long userid);
    Optional<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(Long id, Long roleId);
    Page<UserRoleMapping> getAllUserRoleMappingsWithPagination(Pageable pageable);
}
