package com.platzi_play.persistence.mapper;

import com.platzi_play.persistence.entity.Genero;
import org.mapstruct.Named;

public class GeneroMapper {

    @Named("stringTogenero")
    public static Genero stringTogenero(String genero){
        if (genero == null) {
            return null;
        }
     return switch (genero.toUpperCase()) {

            case "ACCION"  -> Genero.ACCTION;
            case "COMEDIA" -> Genero.COMEDY;
            case "DRAMA" -> Genero.DRAMA;
            case "ANIMADA" -> Genero.ANIMATED;
            case "TERROR" -> Genero.HORROR;
            case "CIENCIA_FICCION" -> Genero.SCI_IF;
            default -> null;
        };
    }

    @Named("generoToString")
    public static String generoToString(Genero genero) {
        if (genero == null) {
            return null;
        }
       return switch (genero) {
           case ACCTION -> "ACCION";
            case COMEDY -> "COMEDIA";
            case DRAMA -> "DRAMA";
            case ANIMATED -> "ANIMADA";
            case HORROR -> "TERROR";
            case SCI_IF -> "CIENCIA_FICCION";
        };
    }
}
