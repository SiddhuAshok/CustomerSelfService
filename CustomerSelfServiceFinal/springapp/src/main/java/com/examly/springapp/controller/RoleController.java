package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping
    public ResponseEntity<?> createRole(@RequestBody(required = false) Role role){
        if(role == null || role.getRoleName() == null || role.getRoleName().trim().isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        Role created=roleService.addRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Role>> getAllRolesWithPagination(@PathVariable int page, @PathVariable int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Page<Role> result = roleService.getAllRolesWithPagination(pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/paginated")
    public ResponseEntity<?> getAllRolesWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sort){
            Pageable pageable=PageRequest.of(page, size, Sort.by(sort));
            Page<Role> result= roleService.getAllRolesWithPagination(pageable);
            return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles(){
        List<Role> roles=roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleById(@PathVariable Long id){
            Optional<Role> role=roleService.getRoleById(id);
            if(role.isPresent()){
                return ResponseEntity.ok(role.get());
            }
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id,@RequestBody Role role){
        Role updated=roleService.updateRole(id, role);
        if(updated!=null){
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id){
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }

}









