package com.logistics.auth.repository;

import com.logistics.auth.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUsername(String username);

    boolean existsByUsername(String username);
    
    List<UserAccount> findByBranchId(Long branchId);
    
    //List<UserAccount> findByRegionalId(Long regionalId);
}
