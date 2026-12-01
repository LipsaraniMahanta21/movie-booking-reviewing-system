package com.project.movie_book_review.dto;

import com.project.movie_book_review.entity.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private long id;
    private String name;
    private String email;
    private String mobile;
    private Role role;
}
