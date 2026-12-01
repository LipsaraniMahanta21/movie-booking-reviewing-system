package com.project.movie_book_review.dto;

import com.project.movie_book_review.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class UserRequest {

    private long id;

    @NotBlank(message = "User name is Mandatory")
    private String name;

    @NotBlank(message = "password is Mandatory")
    @Size(min=8,message = "Password must contain at least 8 characters")
    private String password;


    private Role role;

    @NotBlank(message = "Mobile is Mandatory")
    private String mobile;

    @NotBlank(message = "Email is Mandatory")
    @Email(message = "Please provide a valid Email")
    private String email;

    private List<TicketResource> tickets;
}
