package br.gov.emprel.coreto.service;

import br.gov.emprel.coreto.model.dto.*;
import br.gov.emprel.coreto.model.enums.TipoUsuario;
import br.gov.emprel.coreto.model.*;
import br.gov.emprel.coreto.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchmakingService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private OportunidadeRepository oportunidadeRepository;
    
    public List<MatchResult> buscarMatchesParaUsuario(Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) {
            return new ArrayList<>();
        }
        
        Usuario usuario = usuarioOpt.get();
        List<Oportunidade> oportunidadesAbertas = oportunidadeRepository.findOportunidadesAbertas();
        
        return oportunidadesAbertas.stream()
                .map(oportunidade -> calcularMatch(usuario, oportunidade))
                .filter(match -> match.getScore() > 0.0)
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
    }
    
    public List<MatchResult> buscarCandidatosParaOportunidade(Long oportunidadeId) {
        Optional<Oportunidade> oportunidadeOpt = oportunidadeRepository.findById(oportunidadeId);
        if (oportunidadeOpt.isEmpty()) {
            return new ArrayList<>();
        }
        
        Oportunidade oportunidade = oportunidadeOpt.get();
        List<Usuario> usuarios = usuarioRepository.findAll();
        
        return usuarios.stream()
                .filter(usuario -> usuario.getTipo() == TipoUsuario.RESOLVEDOR || usuario.getTipo() == TipoUsuario.TALENTO)
                .map(usuario -> calcularMatch(usuario, oportunidade))
                .filter(match -> match.getScore() > 0.0)
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
    }
    
    private MatchResult calcularMatch(Usuario usuario, Oportunidade oportunidade) {
        Set<String> tokensUsuario = usuario.getTokens().stream()
                .map(ut -> ut.getToken().getNome())
                .collect(Collectors.toSet());
        
        Set<String> tokensOportunidade = oportunidade.getTokens().stream()
                .map(ot -> ot.getToken().getNome())
                .collect(Collectors.toSet());
        
        // Calcular interseção (tokens em comum)
        Set<String> tokensComuns = new HashSet<>(tokensUsuario);
        tokensComuns.retainAll(tokensOportunidade);
        
        if (tokensComuns.isEmpty()) {
            return new MatchResult(usuario, oportunidade, 0.0, tokensComuns);
        }
        
        // Calcular score ponderado
        double score = calcularScorePonderado(usuario, oportunidade, tokensComuns);
        
        return new MatchResult(usuario, oportunidade, score, tokensComuns);
    }
    
    private double calcularScorePonderado(Usuario usuario, Oportunidade oportunidade, Set<String> tokensComuns) {
        double scoreTotalUsuario = 0.0;
        double scoreTotalOportunidade = 0.0;
        int countComuns = 0;
        
        for (String tokenNome : tokensComuns) {
            // Peso do token no usuário
            double pesoUsuario = usuario.getTokens().stream()
                    .filter(ut -> ut.getToken().getNome().equals(tokenNome))
                    .mapToDouble(ut -> ut.getRelevancia() * ut.getToken().getPeso())
                    .findFirst().orElse(1.0);
            
            // Peso do token na oportunidade
            double pesoOportunidade = oportunidade.getTokens().stream()
                    .filter(ot -> ot.getToken().getNome().equals(tokenNome))
                    .mapToDouble(ot -> ot.getRelevancia() * ot.getToken().getPeso())
                    .findFirst().orElse(1.0);
            
            scoreTotalUsuario += pesoUsuario;
            scoreTotalOportunidade += pesoOportunidade;
            countComuns++;
        }
        
        // Score base: média dos pesos * quantidade de matches
        double scoreBase = (scoreTotalUsuario + scoreTotalOportunidade) / 2.0;
        
        // Bonus por diversidade (mais tokens em comum = melhor match)
        double bonusDiversidade = Math.log(countComuns + 1) * 0.1;
        
        // Score final (normalizado entre 0 e 1)
        return Math.min(1.0, (scoreBase + bonusDiversidade) / 5.0);
    }
}