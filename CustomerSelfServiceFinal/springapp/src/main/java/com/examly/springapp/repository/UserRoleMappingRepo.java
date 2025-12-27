package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.UserRoleMapping;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping,Long> {
    @Query("Select urm from UserRoleMapping urm where urm.user.id = :userId")
    List<UserRoleMapping> findByUserId(@Param("userId") Long userId);

    @Query("Select urm from UserRoleMapping urm where urm.user.id = :userId and urm.role.id = :roleId")
    Optional<UserRoleMapping> findByUserIdAndRoleId(@Param("userId") Long userId, @Param("roleId") Long roleId);
}
