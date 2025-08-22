package com.platzi_play.domain.dto;

import com.platzi_play.persistence.entity.Genero;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record UpdateMovieDto(

        @NotNull(message = "el titulo es obligatorio")
        String title,
        @PastOrPresent(message = "la fecha no puede ser futura")
        LocalDate releaseDate,
        @Min(value = 0, message = "la duracion debe ser mayor o igual a 0")
        @Max(value = 5, message = "la duracion debe ser menor o igual a 5")
        Double rating
) {

}
