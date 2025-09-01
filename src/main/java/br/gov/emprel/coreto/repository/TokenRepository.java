package br.gov.emprel.coreto.repository;

import br.gov.emprel.coreto.model.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByNome(String nome);
}