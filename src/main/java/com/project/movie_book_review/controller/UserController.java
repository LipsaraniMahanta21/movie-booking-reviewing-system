package com.project.movie_book_review.controller;

import com.project.movie_book_review.dto.BookingRequest;
import com.project.movie_book_review.dto.TicketResource;
import com.project.movie_book_review.dto.UserRequest;
import com.project.movie_book_review.dto.UserResponse;
import com.project.movie_book_review.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    Logger logger;

    @PostMapping("/{register}")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest userRequest) {
        UserResponse userResponse=userService.register(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }
}
