package br.com.salgados.Massas.Salgados.service;

import br.com.salgados.Massas.Salgados.entity.User;
import br.com.salgados.Massas.Salgados.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

        public User save(User user){
            return userRepository.save(user);
        }
}
