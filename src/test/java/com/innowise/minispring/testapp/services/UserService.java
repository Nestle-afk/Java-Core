package com.innowise.minispring.testapp.services;

import com.innowise.minispring.annotations.*;
import com.innowise.minispring.testapp.repositories.UserRepository;
import lombok.Getter;

@Component
public class UserService {
    @Autowired
    @Getter
    private UserRepository userRepository;

    private String status = "not initialized";

    public String getUserInfo() {
        return userRepository.findUser() + " processed by UserService";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
