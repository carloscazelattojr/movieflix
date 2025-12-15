package br.com.carlosjunior.moveflix.response;

import lombok.Builder;

import java.time.Instant;

@Builder
public record TokenResponse(
        String token,
        String type,
        Instant expired
) {
}
