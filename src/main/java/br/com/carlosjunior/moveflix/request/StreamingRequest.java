package br.com.carlosjunior.moveflix.request;

import jakarta.validation.constraints.NotBlank;

public record StreamingRequest(
        @NotBlank(message = "Nome do Streaming é obrigatório")
        String name
) {
}
