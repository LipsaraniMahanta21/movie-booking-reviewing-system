package com.project.movie_book_review.service;

import com.project.movie_book_review.Exception.ResourceAlreadyExistException;
import com.project.movie_book_review.dto.UserRequest;
import com.project.movie_book_review.dto.UserResponse;
import com.project.movie_book_review.entity.Role;
import com.project.movie_book_review.entity.User;
import com.project.movie_book_review.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    Logger log;

    @Transactional
    public UserResponse register(UserRequest userRequest){
        if(userRepository.existsByEmail(userRequest.getEmail())){
            throw new ResourceAlreadyExistException("Email is already exist");
        }
        User user= User.builder()
                .name(userRequest.getName())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .mobile(userRequest.getMobile())
                .email(userRequest.getEmail())
                .role(Role.USER)
                .build();

        User savedUser=userRepository.saveAndFlush(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .mobile(savedUser.getMobile())
                .role(savedUser.getRole())
                .build();
    }
}
