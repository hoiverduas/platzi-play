package com.platzi_play.persistence.crud;

import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.domain.exception.MovieAlreadyExistException;
import com.platzi_play.domain.repository.MovieRepository;
import com.platzi_play.persistence.entity.Genero;
import com.platzi_play.persistence.entity.MovieEntity;
import com.platzi_play.persistence.mapper.MovieMapper;
import com.platzi_play.domain.exception.MovieNoFound;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class MovieEntityRepository implements MovieRepository {

    private final CrudMovierepository crudMovierepository;
    private final MovieMapper movieMapper;
    public final static String MOVIE_NOT_FOUND = "Movie not found";
    public final static String MOVIE_ALREADY_EXIST = "Movie already exists ";

    @Override
    public List<MovieDto> getAllMovies() {
        List<MovieEntity> movieEntities = (List<MovieEntity>) this.crudMovierepository.findAll();
        return this.movieMapper.toMovieListDto(movieEntities);
    }

    @Override
    public MovieDto getById(Long id) throws MovieNoFound {
        MovieEntity movieEntity = this.crudMovierepository
                .findById(id)
                .orElseThrow(() -> new MovieNoFound(MOVIE_NOT_FOUND));
        return this.movieMapper.toMovieDto(movieEntity) ;
    }

    @Override
    public MovieDto createMovie(MovieDto movieDto) throws MovieAlreadyExistException {

        this.crudMovierepository.findFirstByTitulo(movieDto.title())
                .ifPresent(existing -> {
                    throw new MovieAlreadyExistException(MOVIE_ALREADY_EXIST + movieDto.title() );
                });

        Genero generoEnum = Genero.valueOf(movieDto.genero().toUpperCase());
        MovieEntity movieEntity = this.movieMapper.toMovieEntity(movieDto);
        return this.movieMapper.toMovieDto(this.crudMovierepository.save(movieEntity));
    }

    @Override
    public MovieDto updateMovie(Long id, UpdateMovieDto updateMovieDto) throws MovieNoFound {
        MovieEntity movieEntity = this.crudMovierepository.findById(id)
                .orElseThrow(() -> new MovieNoFound(MOVIE_NOT_FOUND));

        this.movieMapper.updateMovieEntityFromDto(updateMovieDto, movieEntity);

        MovieEntity updatedMovie = this.crudMovierepository.save(movieEntity);
        return this.movieMapper.toMovieDto(updatedMovie);
    }

    @Override
    public void deleteMovie(Long id) throws MovieNoFound {
        getById(id);
        this.crudMovierepository.deleteById(id);
    }

}
