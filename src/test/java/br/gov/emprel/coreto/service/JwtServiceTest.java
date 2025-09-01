// src/test/java/br/gov/emprel/coreto/service/JwtServiceTest.java
package br.gov.emprel.coreto.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class JwtServiceTest {
    
    @Autowired
    private JwtService jwtService;
    
    @Test
    void deveGerarTokenValido() {
        // Given
        String username = "teste@email.com";
        
        // When
        String token = jwtService.generateToken(username);
        
        // Then
        assertNotNull(token);
        assertFalse(token.isEmpty());
        assertTrue(jwtService.validateToken(token));
        assertEquals(username, jwtService.getUsernameFromToken(token));
    }
    
    @Test
    void deveRejeitarTokenInvalido() {
        // Given
        String tokenInvalido = "token-invalido-fake";
        
        // When & Then
        assertFalse(jwtService.validateToken(tokenInvalido));
    }
}