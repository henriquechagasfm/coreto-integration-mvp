// src/test/java/br/gov/emprel/coreto/CoretoApplicationTest.java
package br.gov.emprel.coreto;

import br.gov.emprel.coreto.repository.OportunidadeRepository;
import br.gov.emprel.coreto.model.Oportunidade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
class CoretoApplicationTest {
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    @Test
    void contextLoads() {
        // Teste básico para verificar se o contexto carrega
        assertNotNull(oportunidadeRepository);
    }
    
    @Test
    void deveSalvarOportunidade() {
        // Given
        Oportunidade oportunidade = new Oportunidade();
        oportunidade.setTitulo("Teste");
        oportunidade.setDescricao("Descrição teste");
        oportunidade.setDataFechamento(LocalDate.now().plusDays(30));
        oportunidade.setUrlOriginal("https://teste.com");
        oportunidade.setFonteId(1L);
        
        // When
        Oportunidade salva = oportunidadeRepository.save(oportunidade);
        
        // Then
        assertNotNull(salva.getId());
        assertEquals("Teste", salva.getTitulo());
    }
}