package br.com.carlosjunior.moveflix.config;

import lombok.Builder;

@Builder
public record JWTUserDetail(
        Long id,
        String name,
        String email
) {
}
