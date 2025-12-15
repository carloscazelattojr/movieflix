package br.com.carlosjunior.moveflix.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI getOpenAPI() {

        Contact contact = new Contact();
        contact.setUrl("https://github.com/carlosjunior/moveflix");
        contact.setName("Carlos Junior");
        contact.setEmail("carlosjunior@gmail.com");


        Info info = new Info();
        info.title("API Moveflix");
        info.version("1.0");
        info.description("Aplicação para gerenciamento de catálogo de filmes");
        info.contact(contact);

        return new OpenAPI().info(info);
    }
}
