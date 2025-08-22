package com.platzi_play.web.controller;


import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.SuggestRequestDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.domain.exception.MovieAlreadyExistException;
import com.platzi_play.domain.service.MovieService;
import com.platzi_play.domain.service.PlatziPlayIAService;
import com.platzi_play.domain.exception.MovieNoFound;
import io.swagger.v3.oas.annotations.OpenAPI31;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.platzi_play.persistence.crud.MovieEntityRepository.MOVIE_NOT_FOUND;

@RestController
@RequiredArgsConstructor
@RequestMapping("/movies")
@Validated
@Tag(name = "Movies", description = "Operations related to movies")
public class MovieController {

    private final MovieService movieService;
    private final PlatziPlayIAService platziPlayIAService;

    @GetMapping
    public ResponseEntity<List<MovieDto>> getAllMovie(){
        return ResponseEntity.ok((List<MovieDto>) movieService.getAllmovies());

    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get movie by ID",
            description = "Retrieve a movie by its unique identifier",
            responses ={
                    @ApiResponse (responseCode = "200", description = "Movie found"),
                    @ApiResponse (
                            responseCode = "404", description = "Movie not found",
                            content = @Content
                    )

            }
    )
    public ResponseEntity<MovieDto> getById(@PathVariable("id") Long id) throws MovieNoFound {
        if (id == null) {
            throw new MovieNoFound(MOVIE_NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.movieService.getById(id));
    }

    @PostMapping
    public ResponseEntity<MovieDto> createMovie(@RequestBody @Valid MovieDto movieDto) throws MovieAlreadyExistException {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(this.movieService.createMovie(movieDto));
    }

    @PostMapping("/suggest")
    public ResponseEntity<String> genetareMovieSuggestions(@RequestBody SuggestRequestDto suggestRequestDto) {
        // Lógica para generar sugerencias de películas
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.platziPlayIAService
                        .generateMoviesSugestion(suggestRequestDto.userPreference()));
    }


    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie( @PathVariable("id") Long id,
                                                 @RequestBody @Valid UpdateMovieDto updateMovieDto) throws MovieNoFound {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.movieService.updateMovie(id, updateMovieDto));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable("id") Long id) throws MovieNoFound {
        this.movieService.deleteMovie(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
