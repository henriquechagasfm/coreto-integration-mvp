package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.Oportunidade;
import br.gov.emprel.coreto.model.dto.OportunidadeDTO;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OportunidadeMapper {
    
    public OportunidadeDTO toDTO(Oportunidade oportunidade) {
        List<String> tokensNomes = oportunidade.getTokens().stream()
                .map(ot -> ot.getToken().getNome())
                .collect(Collectors.toList());
        
        return new OportunidadeDTO(
            oportunidade.getId(),
            oportunidade.getTitulo(),
            oportunidade.getDescricao(),
            oportunidade.getValor(),
            oportunidade.getDataFechamento(),
            oportunidade.getUrlOriginal(),
            oportunidade.getFonteId(),
            oportunidade.getStatus(),
            oportunidade.getCreatedAt(),
            tokensNomes
        );
    }
    
    public List<OportunidadeDTO> toDTOList(List<Oportunidade> oportunidades) {
        return oportunidades.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}