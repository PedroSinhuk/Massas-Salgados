package br.com.salgados.Massas.Salgados.controller;

import br.com.salgados.Massas.Salgados.entity.User;
import br.com.salgados.Massas.Salgados.mapper.UserMapper;
import br.com.salgados.Massas.Salgados.request.UserRequest;
import br.com.salgados.Massas.Salgados.response.UserResponse;
import br.com.salgados.Massas.Salgados.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/massal/auth")
public class authController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest userRequest){
        User savedUser = userService.save(UserMapper.toUser(userRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(savedUser));
    }
}
