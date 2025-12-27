package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role addRole(Role role){
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAllRoles(){
        return roleRepo.findAll();
    }

    @Override
    public Optional<Role> getRoleById(Long id){
        return roleRepo.findById(id);
    }

    @Override
    public Role updateRole(Long id, Role role){
        Optional<Role> existing=roleRepo.findById(id);
        if(existing.isPresent()){
            Role r=existing.get();
            if(role.getRoleName()!=null){
                r.setRoleName(role.getRoleName());
            }
            return roleRepo.save(r);
        }
        return null;
    }

    @Override
    public void deleteRole(Long id){
        roleRepo.deleteById(id);
    }

    @Override
    public Page<Role> getAllRolesWithPagination(Pageable pageable){
        return roleRepo.findAll(pageable);
    }
}


