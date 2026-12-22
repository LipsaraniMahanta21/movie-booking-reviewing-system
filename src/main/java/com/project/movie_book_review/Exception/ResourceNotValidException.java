package com.project.movie_book_review.Exception;

public class ResourceNotValidException extends RuntimeException{
    public ResourceNotValidException(String message){
        super(message);
    }
}
