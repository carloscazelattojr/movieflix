package br.com.carlosjunior.moveflix.request;

import lombok.Builder;

@Builder
public record UserRequest(
        String name,
        String email,
        String password
) {
}
