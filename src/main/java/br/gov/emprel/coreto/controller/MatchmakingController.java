package br.gov.emprel.coreto.controller;

import br.gov.emprel.coreto.service.MatchmakingService;
import br.gov.emprel.coreto.service.OportunidadeMapper;
import br.gov.emprel.coreto.model.dto.MatchResultDTO;
import br.gov.emprel.coreto.model.dto.MatchResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/matchmaking")
public class MatchmakingController {
    
    @Autowired
    private MatchmakingService matchmakingService;
    
    @Autowired
    private OportunidadeMapper oportunidadeMapper;
    
    @GetMapping("/usuario/{usuarioId}/oportunidades")
    public List<MatchResultDTO> buscarOportunidadesParaUsuario(@PathVariable Long usuarioId) {
        return matchmakingService.buscarMatchesParaUsuario(usuarioId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @GetMapping("/oportunidade/{oportunidadeId}/candidatos")
    public List<MatchResultDTO> buscarCandidatosParaOportunidade(@PathVariable Long oportunidadeId) {
        return matchmakingService.buscarCandidatosParaOportunidade(oportunidadeId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @GetMapping("/usuario/{usuarioId}/top-matches")
    public List<MatchResultDTO> buscarTopMatches(@PathVariable Long usuarioId, 
                                               @RequestParam(defaultValue = "5") int limite) {
        return matchmakingService.buscarMatchesParaUsuario(usuarioId)
                .stream()
                .limit(limite)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private MatchResultDTO convertToDTO(MatchResult matchResult) {
        return new MatchResultDTO(
            matchResult.getUsuario().getId(),
            matchResult.getUsuario().getNome(),
            matchResult.getUsuario().getTipo().toString(),
            oportunidadeMapper.toDTO(matchResult.getOportunidade()),
            matchResult.getScore(),
            matchResult.getTokensComuns(),
            matchResult.getNivelMatch()
        );
    }
}