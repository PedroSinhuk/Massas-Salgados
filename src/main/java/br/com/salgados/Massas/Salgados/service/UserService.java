package br.com.salgados.Massas.Salgados.service;

import br.com.salgados.Massas.Salgados.entity.User;
import br.com.salgados.Massas.Salgados.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

        public User save(User user){
            String password = user.getPassword();
            user.setPassword(passwordEncoder.encode(password));//criptografia da senha
            return userRepository.save(user);
        }
}
