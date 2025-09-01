// src/test/java/br/gov/emprel/coreto/repository/OportunidadeRepositoryTest.java
package br.gov.emprel.coreto.controller;

import br.gov.emprel.coreto.model.Oportunidade;
import br.gov.emprel.coreto.repository.OportunidadeRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@TestPropertySource(locations = "classpath:application-test.properties")
class OportunidadeRepositoryTest {
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    @Test
    void deveSalvarEBuscarOportunidade() {
        // Given
        Oportunidade oportunidade = new Oportunidade();
        oportunidade.setTitulo("Teste Repository");
        oportunidade.setDescricao("Descrição teste");
        oportunidade.setDataFechamento(LocalDate.now().plusDays(30));
        oportunidade.setUrlOriginal("https://teste.com");
        oportunidade.setFonteId(1L);
        
        // When
        Oportunidade salva = oportunidadeRepository.save(oportunidade);
        
        // Then
        assertNotNull(salva.getId());
        assertEquals("Teste Repository", salva.getTitulo());
    }
    
    @Test
    void deveBuscarOportunidadesAbertas() {
        // Given
        Oportunidade oportunidadeAberta = new Oportunidade();
        oportunidadeAberta.setTitulo("Aberta");
        oportunidadeAberta.setDataFechamento(LocalDate.now().plusDays(10));
        oportunidadeAberta.setUrlOriginal("https://teste.com");
        oportunidadeAberta.setFonteId(1L);
        oportunidadeRepository.save(oportunidadeAberta);
        
        // When
        List<Oportunidade> abertas = oportunidadeRepository.findOportunidadesAbertas();
        
        // Then
        assertFalse(abertas.isEmpty());
        assertTrue(abertas.get(0).getDataFechamento().isAfter(LocalDate.now()));
    }
}