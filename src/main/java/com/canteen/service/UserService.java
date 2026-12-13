package com.canteen.service;

import com.canteen.entity.*;
import com.canteen.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Service @RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    @Override
    public UserDetails loadUserByUsername(String email) {
        User u = users.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("No account"));
        return org.springframework.security.core.userdetails.User
                .withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).build();
    }

    public User byEmail(String email) { return users.findByEmail(email).orElseThrow(); }

    public void register(String name, String email, String password, Role role) {
        String mail = email.trim().toLowerCase();
        if (name.isBlank() || !mail.contains("@") || password.length() < 6)
            throw new IllegalArgumentException("Enter a name, a valid email and a password of 6+ characters.");
        if (users.findByEmail(mail).isPresent())
            throw new IllegalArgumentException("That email is already registered.");
        User u = new User();
        u.setName(name.trim());
        u.setEmail(mail);
        u.setPassword(encoder.encode(password));
        u.setRole(role);
        users.save(u);
    }
}
