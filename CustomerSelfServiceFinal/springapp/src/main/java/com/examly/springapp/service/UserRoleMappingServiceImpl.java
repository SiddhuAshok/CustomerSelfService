package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService{
    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping addUserRoleMapping(UserRoleMapping userRoleMapping) {
        return userRoleMappingRepo.save(userRoleMapping);
    }

    @Override
    public void deleteUserRoleMapping(Long id) {
        userRoleMappingRepo.deleteById(id);
    }

    @Override
    public List<UserRoleMapping> getAllUserRoleMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public Page<UserRoleMapping> getAllUserRoleMappingsWithPagination(Pageable pageable) {
        return userRoleMappingRepo.findAll(pageable);
    }

    @Override
    public Optional<UserRoleMapping> getUserRoleMappingById(Long id) {
        return userRoleMappingRepo.findById(id);
    }

    @Override
    public Optional<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(Long id, Long roleId) {
        return userRoleMappingRepo.findByUserIdAndRoleId(id, roleId);
    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userid) {
        return userRoleMappingRepo.findByUserId(userid);
    }

    @Override
    public UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping userRoleMapping) {
        Optional<UserRoleMapping> existing= userRoleMappingRepo.findById(id);
        if(existing.isPresent()){
            UserRoleMapping urm=existing.get();
            if(userRoleMapping.getUser()!=null){
                urm.setUser(userRoleMapping.getUser());
            }
            if(userRoleMapping.getRole()!=null){
                urm.setRole(userRoleMapping.getRole());
            }
            return userRoleMappingRepo.save(urm);
        }
        return null;
    }    
}
