package com.examly.springapp.controller;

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

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;

@RestController
@RequestMapping("/api/accountStatusLogs") 

public class AccountStatusLogController {
    @Autowired
    private AccountStatusLogService accountStatusLogService;

    @PostMapping
    public ResponseEntity<AccountStatusLog> createLog(@RequestBody AccountStatusLog accountStatusLog){
        AccountStatusLog created=accountStatusLogService.addAccountStatusLog(accountStatusLog);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoles(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sort){
            Pageable pageable=PageRequest.of(page, size, Sort.by(sort));
            Page<AccountStatusLog> result= accountStatusLogService.getAllAccountStatusLogsWithPagination(pageable);
            return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLogById(@PathVariable Long id){
            Optional<AccountStatusLog> log=accountStatusLogService.getAccountStatusLogsById(id);
            if(log.isPresent()){
                return ResponseEntity.ok(log.get());
            }
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateLog(@PathVariable Long id,@RequestBody AccountStatusLog accountStatusLog){
        AccountStatusLog updated=accountStatusLogService.updateAccountStatusLog(id, accountStatusLog);
        if(updated!=null){
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id){
        accountStatusLogService.deleteAccountStatusLog(id);
        return ResponseEntity.noContent().build();
    }
}
