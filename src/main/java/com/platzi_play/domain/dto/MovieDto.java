package com.platzi_play.domain.dto;

import com.platzi_play.persistence.entity.Genero;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDto(


        Long id,

        @NotBlank(message = "el titulo es obligatorio")
        String title,

        @NotNull(message = "la duracion es obligatoria")
        Integer duration,

        @NotBlank(message = "el genero es obligatorio")
        String genero,

        @NotNull(message = "la fecha de estreno es obligatoria")
        @PastOrPresent(message = "la fecha no puede ser futura")
        LocalDate releaseDate,

        @NotNull(message = "la clasificacion es obligatoria")
        @DecimalMin(value = "0.0", message = "la duracion debe ser mayor o igual a 0")
        @DecimalMax(value = "5.0", message = "la duracion debe ser menor o igual a 5")
        Double rating,

        @NotNull(message = "el estado es obligatorio")
        String estado
) {

}
