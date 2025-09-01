package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.*;
import br.gov.emprel.coreto.repository.OportunidadeRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.databind.JsonNode;

@Service
public class ProcessamentoOportunidadeService {
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    @Autowired
    private TokenizacaoService tokenizacaoService;

    @Autowired
    private NormalizacaoService normalizacaoService;

    @Transactional
public Oportunidade processarOportunidadeExterna(JsonNode dadosExternos, Long fonteId) {
    
    // Normalizar dados externos
    Oportunidade oportunidade = normalizacaoService.normalizarDadosExternos(dadosExternos, fonteId);

    // Verificar se já existe no banco pelo identificador externo + fonte
    Optional<Oportunidade> existente = oportunidadeRepository
        .findByIdentificadorExterno(
            oportunidade.getIdentificadorExterno()
        );

    if (existente.isPresent()) {
        Oportunidade opExistente = existente.get();
        opExistente.setTitulo(oportunidade.getTitulo());
        opExistente.setDescricao(oportunidade.getDescricao());
        opExistente.setDataFechamento(oportunidade.getDataFechamento());
        opExistente.setValor(oportunidade.getValor());

        // Atualiza tokens (reprocessa se necessário)
        tokenizacaoService.vincularTokensAOportunidade(opExistente, dadosExternos);

        return oportunidadeRepository.save(opExistente);
    }

    // Se não existir → cria novo
    oportunidade = oportunidadeRepository.save(oportunidade);
    tokenizacaoService.vincularTokensAOportunidade(oportunidade, dadosExternos);
    return oportunidadeRepository.save(oportunidade);
}

}