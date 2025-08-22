package com.platzi_play.domain.repository;

import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.domain.exception.MovieAlreadyExistException;
import com.platzi_play.domain.exception.MovieNoFound;

import java.util.List;

public interface MovieRepository {

    List<MovieDto> getAllMovies();
    MovieDto getById(Long id) throws MovieNoFound;
    MovieDto createMovie(MovieDto movieDto) throws MovieAlreadyExistException;
    MovieDto updateMovie(Long id, UpdateMovieDto updateMovieDto) throws MovieNoFound;
    void deleteMovie(Long id) throws MovieNoFound;
}
