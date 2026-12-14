package br.com.salgados.Massas.Salgados.repository;

import br.com.salgados.Massas.Salgados.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Long> {
}
