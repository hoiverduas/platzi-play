package com.platzi_play.domain.service;


import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface PlatziPlayIAService {

    @UserMessage("""
            genera un saludo de bienvenida para los usuarios de {{plataform}}.""")
    String generateGreeting(@V("plataform")String plataform);



    @SystemMessage("""
           Eres un experto en cine que recomienda películas personalizadas según los gustos del usuario.
           Debes recomendar máximo 3 películas.
            No incluyas películas que estén por fuera de la plataforma PlatziPlay.
           """)

    String generateMoviesSugestion(@UserMessage String userMessage);
}
