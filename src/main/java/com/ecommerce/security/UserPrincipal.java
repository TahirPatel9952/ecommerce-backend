package com.ecommerce.security;

import com.ecommerce.user.entity.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.Getter;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * User principal for Spring Security
 * Provides access to the current authenticated user
 */
@Getter
public class UserPrincipal {
    private final User user;
    
    public UserPrincipal(User user) {
        this.user = user;
    }
    
    public static UserPrincipal create(User user) {
        return new UserPrincipal(user);
    }
}

