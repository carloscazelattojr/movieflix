package br.com.carlosjunior.moveflix.mapper;


import br.com.carlosjunior.moveflix.entity.User;
import br.com.carlosjunior.moveflix.request.UserRequest;
import br.com.carlosjunior.moveflix.response.UserResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

    public static User toUser(UserRequest request) {
        return User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password())
                .build();
    }

    public static UserResponse toResponse(User user) {
        return UserResponse
                .builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

}
