package com.investigacion.JavaSpringBoot;

import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.UserMessage;
import org.springframework.beans.factory.annotation.Value;

@AiService
public interface SpringAiService {
    @UserMessage("""
            Genera un saludo de bienvenida a la plataforma de Gestion de Peliculas {{plataform}}.
            Usa menos de 120 caracteres y hazlo con estilo amable.
            """)
    String generateResponse(@V("plataform") String plataform);
}
