package com.platzi_play.persistence.mapper;

import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.persistence.entity.Genero;
import com.platzi_play.persistence.entity.MovieEntity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T01:07:39-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.7 (Microsoft)"
)
@Component
public class MovieMapperImpl implements MovieMapper {

    @Override
    public MovieDto toMovieDto(MovieEntity movieEntity) {
        if ( movieEntity == null ) {
            return null;
        }

        String title = null;
        Integer duration = null;
        LocalDate releaseDate = null;
        Double rating = null;
        String genero = null;
        String estado = null;
        Long id = null;

        title = movieEntity.getTitulo();
        duration = movieEntity.getDuracion();
        releaseDate = movieEntity.getFechaEstreno();
        if ( movieEntity.getClasificacion() != null ) {
            rating = movieEntity.getClasificacion().doubleValue();
        }
        if ( movieEntity.getGenero() != null ) {
            genero = GeneroMapper.stringTogenero( movieEntity.getGenero() ).name();
        }
        if ( movieEntity.getEstado() != null ) {
            estado = EstadoMapper.estadoToString( Boolean.parseBoolean( movieEntity.getEstado() ) );
        }
        id = movieEntity.getId();

        MovieDto movieDto = new MovieDto( id, title, duration, genero, releaseDate, rating, estado );

        return movieDto;
    }

    @Override
    public MovieEntity toMovieEntity(MovieDto movieDto) {
        if ( movieDto == null ) {
            return null;
        }

        MovieEntity movieEntity = new MovieEntity();

        if ( movieDto.genero() != null ) {
            movieEntity.setGenero( GeneroMapper.generoToString( Enum.valueOf( Genero.class, movieDto.genero() ) ) );
        }
        if ( movieDto.estado() != null ) {
            movieEntity.setEstado( String.valueOf( EstadoMapper.stringToEstado( movieDto.estado() ) ) );
        }
        movieEntity.setTitulo( movieDto.title() );
        movieEntity.setDuracion( movieDto.duration() );
        movieEntity.setFechaEstreno( movieDto.releaseDate() );
        if ( movieDto.rating() != null ) {
            movieEntity.setClasificacion( BigDecimal.valueOf( movieDto.rating() ) );
        }
        movieEntity.setId( movieDto.id() );

        return movieEntity;
    }

    @Override
    public void updateMovieEntityFromDto(UpdateMovieDto updateMovieDto, MovieEntity movieEntity) {
        if ( updateMovieDto == null ) {
            return;
        }

        movieEntity.setTitulo( updateMovieDto.title() );
        movieEntity.setFechaEstreno( updateMovieDto.releaseDate() );
        if ( updateMovieDto.rating() != null ) {
            movieEntity.setClasificacion( BigDecimal.valueOf( updateMovieDto.rating() ) );
        }
        else {
            movieEntity.setClasificacion( null );
        }
    }

    @Override
    public List<MovieDto> toMovieListDto(Iterable<MovieEntity> movieEntities) {
        if ( movieEntities == null ) {
            return null;
        }

        List<MovieDto> list = new ArrayList<MovieDto>();
        for ( MovieEntity movieEntity : movieEntities ) {
            list.add( toMovieDto( movieEntity ) );
        }

        return list;
    }
}
