package br.com.carlosjunior.moveflix.config;


import br.com.carlosjunior.moveflix.entity.User;
import br.com.carlosjunior.moveflix.response.TokenResponse;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
public class TokenService {

    @Value("${movieflix.security.secret-key}")
    private String secretKey;

    public TokenResponse generateToken(User user) {

        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        Instant now = Instant.now();
        Instant expired = now.plusSeconds(3600);
        String token = JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userId", user.getId())
                .withClaim("name", user.getName())
                .withExpiresAt(expired)
                .withIssuedAt(now)
                .withIssuer("MovieFlix-API")
                .sign(algorithm);
        return TokenResponse.builder()
                .token(token)
                .type("Bearer")
                .expired(expired)
                .build();
    }

    public Optional<JWTUserDetail> verifyToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);
            DecodedJWT verify = JWT.require(algorithm)
                    .build()
                    .verify(token);

            return Optional.of(JWTUserDetail.builder()
                    .id(verify.getClaim("userId").asLong())
                    .email(verify.getClaim("email").asString())
                    .name(verify.getClaim("name").asString())
                    .email(verify.getSubject())
                    .build());

        } catch (Exception e) {
            return Optional.empty();
        }
    }

}
