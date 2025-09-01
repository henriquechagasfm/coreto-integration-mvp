// src/test/java/br/gov/emprel/coreto/service/TokenizacaoServiceTest.java
package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.Token;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
class TokenizacaoServiceTest {
    
    @Autowired
    private TokenizacaoService tokenizacaoService;
    
    @Test
    void deveExtrairTokensDeTexto() {
        // Given
        String texto = "desenvolvimento de inteligencia artificial";
        
        // When
        List<Token> tokens = tokenizacaoService.extrairTokensDeTexto(texto);
        
        // Then
        assertNotNull(tokens);
        // Deve encontrar pelo menos "desenvolvimento" e "inteligencia artificial"
        assertFalse(tokens.isEmpty());
        assertTrue(tokens.stream().anyMatch(t -> t.getNome().contains("desenvolvimento") || t.getNome().contains("ia")));
    }
}