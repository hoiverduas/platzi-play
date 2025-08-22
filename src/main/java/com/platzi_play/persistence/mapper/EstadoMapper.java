package com.platzi_play.persistence.mapper;

import org.mapstruct.Named;

public class EstadoMapper {


    @Named("estadoToString")
    public static String estadoToString(Boolean estado) {
        if (estado == null) return null;
        return estado ? "D" : "N"; // D o N exacto, un solo carácter
    }

    @Named("stringToEstado")
    public static Boolean stringToEstado(String estado) {
        if (estado == null) return null;
        return switch (estado) {
            case "D" -> true;
            case "N" -> false;
            default -> null;
        };
    }





}
