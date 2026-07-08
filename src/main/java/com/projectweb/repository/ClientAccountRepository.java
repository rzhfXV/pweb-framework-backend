package com.projectweb.repository;

import com.projectweb.entity.ClientAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientAccountRepository extends JpaRepository<ClientAccount, Integer> {
    Optional<ClientAccount> findByEmail(String email);
}
