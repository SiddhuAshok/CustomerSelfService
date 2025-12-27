package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile addProfile(Profile profile){
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles(){
        return profileRepo.findAll();
    }

    @Override
    public Optional<Profile> getProfileById(Long id){
        return profileRepo.findById(id);
    }

    @Override
    public List<Profile> getProfilesByFirstName(String firstName){
        return profileRepo.findByFirstName(firstName);
    }



    @Override
    public Profile updateProfile(Long id, Profile profile){
        Optional<Profile> existing=profileRepo.findById(id);
        if(existing.isPresent()){
            Profile p=existing.get();
            if(profile.getFirstName()!=null){
                p.setFirstName(profile.getFirstName());
            }
            if(profile.getLastName()!=null){
                p.setLastName(profile.getLastName());
            }
            if(profile.getAddress()!=null){
                p.setAddress(profile.getAddress());
            }
            if(profile.getDob()!=null){
                p.setDob(profile.getDob());
            }
            if(profile.getGender()!=null){
                p.setGender(profile.getGender());
            }
            if(profile.getUser()!=null){
                p.setUser(profile.getUser());
            }
            return profileRepo.save(p);
        }
        return null;
    }

    @Override
    public void deleteProfile(Long id){
        profileRepo.deleteById(id);
    }

    @Override
    public List<Profile> searchProfilesByNameAndAddress(String firstName, String address){
        return profileRepo.findByFirstNameAndAddress(firstName, address);
    }

    @Override
    public Page<Profile> getAllProfilesWithPagination(Pageable pagebale){
        return profileRepo.findAll(pagebale);
    }

}
