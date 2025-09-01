// src/test/java/br/gov/emprel/coreto/service/MatchmakingServiceTest.java
package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.*;
import br.gov.emprel.coreto.model.dto.MatchResult;
import br.gov.emprel.coreto.model.enums.TipoUsuario;
import br.gov.emprel.coreto.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
class MatchmakingServiceTest {
    
    @Autowired
    private MatchmakingService matchmakingService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    @Test
    void deveBuscarMatchesBasico() {
        Usuario usuario = new Usuario("teste@email.com", "Teste User", TipoUsuario.RESOLVEDOR);
        usuario = usuarioRepository.save(usuario);
        
        Oportunidade oportunidade = new Oportunidade();
        oportunidade.setTitulo("Vaga Teste");
        oportunidade.setDataFechamento(LocalDate.now().plusDays(30));
        oportunidade.setUrlOriginal("https://teste.com");
        oportunidade.setFonteId(1L);
        oportunidadeRepository.save(oportunidade);
        
        // When
        List<MatchResult> matches = matchmakingService.buscarMatchesParaUsuario(usuario.getId());
        
        // Then
        assertNotNull(matches);
        // Pode estar vazio se não há tokens em comum, mas não deve dar erro
    }
}
