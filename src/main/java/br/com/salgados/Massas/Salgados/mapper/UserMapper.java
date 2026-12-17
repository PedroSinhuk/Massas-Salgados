package br.com.salgados.Massas.Salgados.mapper;

import br.com.salgados.Massas.Salgados.entity.User;
import br.com.salgados.Massas.Salgados.request.UserRequest;
import br.com.salgados.Massas.Salgados.response.UserResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

    public static User toUser(UserRequest userRequest){
        return User.builder()
                .name(userRequest.name())
                .email(userRequest.email())
                .password(userRequest.password())
                .build();
    }

    public static UserResponse toUserResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
