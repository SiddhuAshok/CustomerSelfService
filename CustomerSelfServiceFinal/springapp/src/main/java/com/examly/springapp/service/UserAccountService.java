package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
@Service
public interface UserAccountService {
    UserAccount addUser(UserAccount userAccount);
    List<UserAccount> getAllUsers();
    Optional<UserAccount> getUserById(Long id);
    UserAccount updateUser(long id, UserAccount userAccount);
    void deleteUser(Long id);
    Page<UserAccount> getAllUserswithPagination(Pageable pageable);
}
