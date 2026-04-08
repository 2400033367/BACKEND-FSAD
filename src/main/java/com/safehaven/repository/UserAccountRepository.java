package com.safehaven.repository;

import com.safehaven.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    // Custom method to find users by their role
    List<UserAccount> findByRole(String role);
}