package br.com.carlosjunior.moveflix.service;

import br.com.carlosjunior.moveflix.entity.User;
import br.com.carlosjunior.moveflix.mapper.UserMapper;
import br.com.carlosjunior.moveflix.repository.UserRepository;
import br.com.carlosjunior.moveflix.request.UserRequest;
import br.com.carlosjunior.moveflix.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse save(UserRequest userRequest) {
        User user = UserMapper.toUser(userRequest);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user = repository.save(user);
        return UserMapper.toResponse(user);
    }


}
