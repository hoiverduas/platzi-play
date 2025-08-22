package com.platzi_play.persistence.mapper;


import com.platzi_play.domain.dto.MovieDto;
import com.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi_play.persistence.entity.MovieEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GeneroMapper.class, EstadoMapper.class})
public interface MovieMapper {

    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "duracion", target = "duration")
    @Mapping(source = "fechaEstreno", target = "releaseDate")
    @Mapping(source = "clasificacion", target = "rating")
    @Mapping(source = "genero", target = "genero", qualifiedByName = "stringTogenero") // convierte String a enum
    @Mapping(source = "estado", target = "estado", qualifiedByName = "estadoToString")
    MovieDto toMovieDto(MovieEntity movieEntity);

    @InheritInverseConfiguration
    @Mapping(source = "genero", target = "genero", qualifiedByName = "generoToString") // convierte enum a String
    @Mapping(source = "estado", target = "estado", qualifiedByName = "stringToEstado")
    MovieEntity toMovieEntity(MovieDto movieDto);

    @Mapping(target = "titulo", source = "title")
    @Mapping(target = "fechaEstreno", source = "releaseDate")
    @Mapping(target = "clasificacion", source = "rating")
    void updateMovieEntityFromDto(UpdateMovieDto updateMovieDto , @MappingTarget MovieEntity movieEntity);
    List<MovieDto> toMovieListDto(Iterable<MovieEntity> movieEntities);
}

