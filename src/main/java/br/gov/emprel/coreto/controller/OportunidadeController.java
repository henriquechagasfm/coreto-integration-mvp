package br.gov.emprel.coreto.controller;

import br.gov.emprel.coreto.model.dto.OportunidadeDTO;
import br.gov.emprel.coreto.repository.OportunidadeRepository;
import br.gov.emprel.coreto.service.OportunidadeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/oportunidades")
public class OportunidadeController {
    
    @Autowired
    private OportunidadeRepository repository;
    
    @Autowired
    private OportunidadeMapper mapper;
    
    @GetMapping
    public List<OportunidadeDTO> listarTodas() {
        return mapper.toDTOList(repository.findAll());
    }
    
    @GetMapping("/abertas")
    public List<OportunidadeDTO> listarAbertas() {
        return mapper.toDTOList(repository.findOportunidadesAbertas());
    }
    
    @GetMapping("/{id}")
    public OportunidadeDTO buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }
}