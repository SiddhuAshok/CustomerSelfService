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

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    @Autowired
    private ProfileService profileService;

    @PostMapping
    public ResponseEntity<Profile> createProfile(@RequestBody Profile profile){
        Profile created=profileService.addProfile(profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

     @GetMapping
    public ResponseEntity<List<Profile>> getAllProfiles(){
        List<Profile> profile=profileService.getAllProfiles();
        return ResponseEntity.ok(profile);
    }

    @GetMapping("/paginated")
    public ResponseEntity<?> getAllProfilesWithPagination(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sort){
            Pageable pageable=PageRequest.of(page, size, Sort.by(sort));
            Page<Profile> result= profileService.getAllProfilesWithPagination(pageable);
            return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProfileById(@PathVariable Long id){
            Optional<Profile> profile=profileService.getProfileById(id);
            if(profile.isPresent()){
                return ResponseEntity.ok(profile.get());
            }
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> updateProfile(@PathVariable Long id,@RequestBody Profile profile){
        Profile updated=profileService.updateProfile(id, profile);
        if(updated!=null){
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfie(@PathVariable Long id){
        profileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/name/{firstName}")
    public ResponseEntity<List<Profile>> getProfilesByFirstName(@PathVariable String firstName){
        List<Profile> profiles=profileService.getProfilesByFirstName(firstName);
        return ResponseEntity.ok(profiles);
    }

    @GetMapping("/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> searchProfiles(@PathVariable String firstName,@PathVariable String address){
        List<Profile> profiles=profileService.searchProfilesByNameAndAddress(firstName,address);
        return ResponseEntity.ok(profiles);
    }


}
