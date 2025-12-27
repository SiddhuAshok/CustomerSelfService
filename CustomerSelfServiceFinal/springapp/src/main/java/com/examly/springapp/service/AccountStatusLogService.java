package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.AccountStatusLog;

public interface AccountStatusLogService {
    AccountStatusLog addAccountStatusLog(AccountStatusLog accountStatusLog);
    List<AccountStatusLog> getAllAccountStatusLogs();
    Optional<AccountStatusLog> getAccountStatusLogsById(Long id);
    AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog accountStatusLog);
    void deleteAccountStatusLog(Long id);
    Page<AccountStatusLog> getAllAccountStatusLogsWithPagination(Pageable pageable);
}
