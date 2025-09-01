// src/test/java/br/gov/emprel/coreto/service/NormalizacaoServiceTest.java
package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.Oportunidade;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class NormalizacaoServiceTest {
    
    private NormalizacaoService normalizacaoService;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    void setUp() {
        normalizacaoService = new NormalizacaoService();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    void deveNormalizarTituloBasico() throws Exception {
        String jsonData = """
            {
                "titulo": "Edital de IA"
            }
            """;
        
        JsonNode dadosExternos = objectMapper.readTree(jsonData);
        
        // When
        Oportunidade oportunidade = normalizacaoService.normalizarDadosExternos(dadosExternos, 1L);
        
        // Then
        assertEquals("Edital de IA", oportunidade.getTitulo());
        assertEquals(1L, oportunidade.getFonteId());
        assertNotNull(oportunidade.getDataFechamento());
    }
}