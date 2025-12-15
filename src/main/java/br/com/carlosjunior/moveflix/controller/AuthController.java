package br.com.carlosjunior.moveflix.controller;

import br.com.carlosjunior.moveflix.config.TokenService;
import br.com.carlosjunior.moveflix.config.exceptions.BadRequestException;
import br.com.carlosjunior.moveflix.config.exceptions.NotFoundException;
import br.com.carlosjunior.moveflix.entity.User;
import br.com.carlosjunior.moveflix.request.LoginRequest;
import br.com.carlosjunior.moveflix.request.UserRequest;
import br.com.carlosjunior.moveflix.response.TokenResponse;
import br.com.carlosjunior.moveflix.response.UserResponse;
import br.com.carlosjunior.moveflix.service.AuthService;
import br.com.carlosjunior.moveflix.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest userRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(userRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest login) {
        try {
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(login.email(), login.password());
            Authentication authenticate = authenticationManager.authenticate(authRequest);
            User user = (User) authenticate.getPrincipal();
            return ResponseEntity.ok().body(tokenService.generateToken(user));

        }catch (Exception e) {
            throw new BadRequestException("Credentials invalid");
        }
    }
}