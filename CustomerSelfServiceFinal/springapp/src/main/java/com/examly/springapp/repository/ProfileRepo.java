package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile,Long>{
    @Query("Select p from Profile p where p.firstName = :firstName")
    List<Profile> findByFirstName(@Param("firstName") String firstName);

    @Query("Select p from Profile p where p.firstName = :firstName and p.address = :address")
    List<Profile> findByFirstNameAndAddress(@Param("firstName") String firstName, @Param("address") String address);
}
