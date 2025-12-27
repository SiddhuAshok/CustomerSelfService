package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile addProfile(Profile profile);
    List<Profile> getAllProfiles();
    Optional<Profile> getProfileById(Long id);
    Profile updateProfile(Long id,Profile profile);
    void deleteProfile(Long id);
    List<Profile> getProfilesByFirstName(String firstName);
    List<Profile> searchProfilesByNameAndAddress(String firstName,String address);
    Page<Profile> getAllProfilesWithPagination(Pageable pageable);
}


