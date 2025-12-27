package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
@Service
public class UserAccountServiceImpl implements UserAccountService {
    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserAccount addUser(UserAccount userAccount){
        return userAccountRepo.save(userAccount);
    }

    @Override
    public List<UserAccount> getAllUsers(){
        return userAccountRepo.findAll();
    }

    @Override 
    public Optional<UserAccount> getUserById(Long id){
        return userAccountRepo.findById(id);
    }

    @Override
    public UserAccount updateUser(long id, UserAccount userAccount) {
        Optional<UserAccount> existing = userAccountRepo.findById(id);
        if(existing.isPresent()){
            UserAccount user=existing.get();
            if(userAccount.getUsername()!=null){
                user.setUsername(userAccount.getUsername());
            }
            if(userAccount.getPasswordHash()!=null){
                user.setPasswordHash(userAccount.getPasswordHash());
            }
            if(userAccount.getEmail()!=null){
                user.setEmail(userAccount.getEmail());
            }
            if(userAccount.getPhone()!=null){
                user.setPhone(userAccount.getPhone());
            }
            if(userAccount.getStatus()!=null){
                user.setStatus(userAccount.getStatus());
            }
            return userAccountRepo.save(user);
        }
        return null;
    }

    @Override
    public void deleteUser(Long id){
        userAccountRepo.deleteById(id);
    }

    @Override
    public Page<UserAccount> getAllUserswithPagination(Pageable pageable){
        return userAccountRepo.findAll(pageable);
    }
        
}


