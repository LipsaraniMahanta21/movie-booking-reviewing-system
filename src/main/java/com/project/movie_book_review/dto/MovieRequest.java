package com.project.movie_book_review.dto;

import com.project.movie_book_review.entity.Genre;
import com.project.movie_book_review.entity.Language;
import com.project.movie_book_review.entity.Movie;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequest {
    private String title;
    private Genre genre;
    private Language language;

    public Movie toMovie() {
        return Movie.builder()
                .title(title)
                .genre(genre)
                .language(language)
                .rating(0.0)
                .build();
    }
}
