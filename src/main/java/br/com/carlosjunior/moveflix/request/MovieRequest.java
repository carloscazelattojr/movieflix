package br.com.carlosjunior.moveflix.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(
        @NotBlank(message = "Título do filme é obrigatório")
        String title,

        @NotBlank(message = "Desrição do filme é obrigatório")
        String description,

        @NotBlank(message = "Data do lançamento do filme é obrigatório")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/YYYY")
        LocalDate releaseDate,

        double rating,

        List<Long> categories,

        List<Long> streamings
) {
}
