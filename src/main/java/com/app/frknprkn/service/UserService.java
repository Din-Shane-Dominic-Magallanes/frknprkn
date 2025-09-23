package com.app.frknprkn.service;

import com.app.frknprkn.model.User;
import com.app.frknprkn.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void initUserData() {
        userRepository.save(new User(
                null,
                "admin@test.com",
                "password",
                "ADMIN",
                "admin"
        ));
        userRepository.save(new User(
                null,
                "customer@test.com",
                "password",
                "CUSTOMER",
                "customer"
        ));
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

}
