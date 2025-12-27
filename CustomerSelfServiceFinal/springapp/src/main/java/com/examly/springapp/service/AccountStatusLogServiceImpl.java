package com.examly.springapp.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {
    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    @Override
    public AccountStatusLog addAccountStatusLog(AccountStatusLog accountStatusLog) {
        return accountStatusLogRepo.save(accountStatusLog);
    }

    @Override
    public void deleteAccountStatusLog(Long id) {
        accountStatusLogRepo.deleteById(id);
    }

    @Override
    public Optional<AccountStatusLog> getAccountStatusLogsById(Long id) {
        return accountStatusLogRepo.findById(id);
    }

    @Override
    public List<AccountStatusLog> getAllAccountStatusLogs() {
        return accountStatusLogRepo.findAll();
    }

    @Override
    public Page<AccountStatusLog> getAllAccountStatusLogsWithPagination(Pageable pageable) {
        return accountStatusLogRepo.findAll(pageable);
    }

    @Override
    public AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog accountStatusLog) {
        Optional<AccountStatusLog> existing= accountStatusLogRepo.findById(id);
        if(existing.isPresent()){
            AccountStatusLog log=existing.get();
            if(accountStatusLog.getUser()!=null){
                log.setUser(accountStatusLog.getUser());
            }
            if(accountStatusLog.getOldStatus()!=null){
                log.setOldStatus(accountStatusLog.getOldStatus());
            }
            if(accountStatusLog.getNewStatus()!=null){
                log.setNewStatus(accountStatusLog.getNewStatus());
            }
            if(accountStatusLog.getChangedAt()!=null){
                log.setChangedAt(accountStatusLog.getChangedAt());
            }
            if(accountStatusLog.getChangedBy()!=null){
                log.setChangedBy(accountStatusLog.getChangedBy());
            }
            return accountStatusLogRepo.save(log);
        }
        return null;
    }
}
