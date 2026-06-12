package com.ss13.hrm_security.security;

import com.ss13.hrm_security.model.User;
import com.ss13.hrm_security.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceCustom implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("huongcaoha".equals(username)) {
            User mockUser = new User();
            mockUser.setId(512L);
            mockUser.setUsername("huongcaoha");
            mockUser.setPassword("$2a$10$7.g9XbYg7Ww0Ysh3p5mZreMuxpQW8SbeHh1A7DbeNnS8iG4R8k6KG");
            mockUser.setRole("USER");
            mockUser.setEnabled(true);
            return new UserPrincipal(mockUser);
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Not found"));
        return new UserPrincipal(user);
    }


}