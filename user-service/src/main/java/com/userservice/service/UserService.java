package com.userservice.service;

import com.userservice.dto.LoginRequest;
import com.userservice.model.User;
import com.userservice.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * This service class manages the business logic related to users.
 * It handles operations such as user registration by using underlying infrastructure components like
 * the database (UserRepository) and password hashing (BCryptPasswordEncoder).
 * It processes requests received from the controller layer (AuthController) and directs the data to the
 * database layer.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final RabbitMQProducer rabbitMQProducer;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, RabbitMQProducer rabbitMQProducer){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.rabbitMQProducer = rabbitMQProducer;
    }

    /**
     * Registers a new user in the system.
     * It encrypts the user's password using the BCrypt algorithm before saving it to the database.
     * @param user The user object to be registered.
     * @return The registered user object.
     */
    public User registerUser(User user){
        // Encrypt the user's password before saving it to the database.
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        rabbitMQProducer.sendUserCreatedMessage(savedUser.getId());
        return savedUser;
    }

    public User validateUser(LoginRequest loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElse(null);

        if (user != null && passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return user;
        }
        return null;
    }
}
