package com.platzi_play.domain.exception;

public class MovieAlreadyExistException extends RuntimeException {

    public MovieAlreadyExistException(String message) {
        super(message);
    }
}
