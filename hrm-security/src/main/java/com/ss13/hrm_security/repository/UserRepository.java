package com.ss13.hrm_security.repository;

import com.ss13.hrm_security.model.User;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class UserRepository {

    public Optional<User> findByUsername(String username) {
        return Optional.empty();
    }
}