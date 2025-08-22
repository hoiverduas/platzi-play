package com.platzi_play.domain.service;


import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.domain.exception.MovieAlreadyExistException;
import com.platzi_play.domain.repository.MovieRepository;
import com.platzi_play.domain.exception.MovieNoFound;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movierepository;

    @Tool("buscar todas las películas que existen dentro de la plataforma")
    public List<MovieDto> getAllmovies(){
        return this.movierepository.getAllMovies();
    }

    public MovieDto getById(Long id) throws MovieNoFound {
        return this.movierepository.getById(id);
    }

    public MovieDto createMovie(MovieDto movieDto) throws MovieAlreadyExistException {
        return this.movierepository.createMovie(movieDto);
    }

    public MovieDto updateMovie(Long id, UpdateMovieDto updateMovieDto) throws MovieNoFound {
        return this.movierepository.updateMovie(id, updateMovieDto);
    }

    public void deleteMovie(Long id) throws MovieNoFound {
        this.movierepository.deleteMovie(id);
    }


}
