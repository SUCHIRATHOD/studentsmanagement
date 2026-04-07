package com.studentmanagement.service;

import com.studentmanagement.model.User;
import com.studentmanagement.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void initAdmin() {
        if (userRepository.findByRole(User.Role.ADMIN).isEmpty()) {
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@admin.com");
            admin.setPassword("admin");
            admin.setRole(User.Role.ADMIN);
            userRepository.save(admin);
        }
    }

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User authenticate(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt.get();
        }
        return null;
    }

    public List<User> getStudents() {
        return userRepository.findByRole(User.Role.STUDENT);
    }

    public List<User> getTrainers() {
        return userRepository.findByRole(User.Role.TRAINER);
    }

    public long getTotalStudents() {
        return userRepository.findByRole(User.Role.STUDENT).size();
    }
    
    public long getTotalTrainers() {
        return userRepository.findByRole(User.Role.TRAINER).size();
    }
    
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
