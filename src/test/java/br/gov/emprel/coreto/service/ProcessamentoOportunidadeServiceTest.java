// src/test/java/br/gov/emprel/coreto/service/ProcessamentoOportunidadeServiceTest.java
package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.Oportunidade;
import br.gov.emprel.coreto.repository.OportunidadeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Transactional
class ProcessamentoOportunidadeServiceTest {
    
    @Autowired
    private ProcessamentoOportunidadeService processamentoService;
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    @Test
    void deveProcessarOportunidadeExterna() throws Exception {
        // Given
        String jsonData = """
            {
                "titulo": "Edital Processamento",
                "descricao": "Teste de processamento",
                "dataFechamento": "2025-12-31",
                "url": "https://teste.com",
                "id": "TEST-001"
            }
            """;
        
        JsonNode dadosExternos = new ObjectMapper().readTree(jsonData);
        
        // When
        Oportunidade resultado = processamentoService.processarOportunidadeExterna(dadosExternos, 1L);
        
        // Then
        assertNotNull(resultado);
        assertEquals("Edital Processamento", resultado.getTitulo());
        assertNotNull(resultado.getId());
        
        // Verificar se foi salvo no banco
        assertTrue(oportunidadeRepository.existsById(resultado.getId()));
    }
}