package com.platzi_play.persistence.crud;

import com.platzi_play.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudMovierepository extends CrudRepository<MovieEntity, Long> {

    Optional<MovieEntity> findFirstByTitulo(String titulo);

}
