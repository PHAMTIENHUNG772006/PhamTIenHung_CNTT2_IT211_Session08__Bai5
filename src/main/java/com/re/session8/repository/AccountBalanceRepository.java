package com.re.session8.repository;

import com.re.session8.model.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository
        extends JpaRepository<AccountBalance, String> {
}
