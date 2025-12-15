package br.com.carlosjunior.moveflix.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record MovieResponse(

        Long id,

        String title,

        String description,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/YYYY")
        LocalDate releaseDate,

        double rating,

        List<CategoryResponse> categories,

        List<StreamingResponse> streamings

) {
}
