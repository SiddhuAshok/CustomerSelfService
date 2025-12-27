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

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {
    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> assignRoleToUser(@RequestBody UserRoleMapping userRoleMapping){
        UserRoleMapping created=userRoleMappingService.addUserRoleMapping(userRoleMapping);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappings(){
        List<UserRoleMapping> result=userRoleMappingService.getAllUserRoleMappings();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/paginated")
    public ResponseEntity<?> getAllUserMappingsWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sort){
            Pageable pageable=PageRequest.of(page, size, Sort.by(sort));
            Page<UserRoleMapping> result= userRoleMappingService.getAllUserRoleMappingsWithPagination(pageable);
            return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMappingsById(@PathVariable Long id){
            Optional<UserRoleMapping> mapping=userRoleMappingService.getUserRoleMappingById(id);
            if(mapping.isPresent()){
                return ResponseEntity.ok(mapping.get());
            }
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateMapping(@PathVariable Long id,@RequestBody UserRoleMapping userRoleMapping){
        UserRoleMapping updated=userRoleMappingService.updateUserRoleMapping(id, userRoleMapping);
        if(updated!=null){
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id){
        userRoleMappingService.deleteUserRoleMapping(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getRolesByUserId(@PathVariable Long userId){
        List<UserRoleMapping> mappings=userRoleMappingService.getUserRoleMappingsByUserId(userId);
        if(mappings.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> getMappingByUserAndRoleId(@PathVariable long userId,@PathVariable long roleId){
        Optional<UserRoleMapping> mapping=userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId,roleId );
        if(mapping.isPresent()){
            return ResponseEntity.ok(mapping.get());
        }
        return ResponseEntity.notFound().build();
        }
}
