package com.ecommerce.user.repository;

import com.ecommerce.user.entity.Role;
import com.ecommerce.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(Role role);
    
    List<User> findByRoleAndApproved(Role role, Boolean approved);
    
    @Query("SELECT u FROM User u WHERE u.role = 'WHOLESALER' AND u.approved = false")
    List<User> findPendingWholesalerApprovals();
}

