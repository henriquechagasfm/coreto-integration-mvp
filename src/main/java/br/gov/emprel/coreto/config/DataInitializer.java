package br.gov.emprel.coreto.config;

import br.gov.emprel.coreto.model.*;
import br.gov.emprel.coreto.model.enums.TipoUsuario;
import br.gov.emprel.coreto.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements ApplicationRunner {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private TokenRepository tokenRepository;
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        if (usuarioRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Buscar ou criar tokens (IGUAL ANTERIOR)
        Token tokenIA = tokenRepository.findByNome("ia")
            .orElseGet(() -> tokenRepository.save(new Token("ia", "TECNOLOGIA")));
            
        Token tokenDev = tokenRepository.findByNome("desenvolvimento")
            .orElseGet(() -> tokenRepository.save(new Token("desenvolvimento", "SKILL")));
            
        Token tokenBlockchain = tokenRepository.findByNome("blockchain")
            .orElseGet(() -> tokenRepository.save(new Token("blockchain", "TECNOLOGIA")));
        
        // ADICIONAR NOVOS TOKENS
        Token tokenMobile = tokenRepository.findByNome("mobile")
            .orElseGet(() -> tokenRepository.save(new Token("mobile", "TECNOLOGIA")));
            
        Token tokenSaude = tokenRepository.findByNome("saude")
            .orElseGet(() -> tokenRepository.save(new Token("saude", "AREA")));
            
        Token tokenEducacao = tokenRepository.findByNome("educacao")
            .orElseGet(() -> tokenRepository.save(new Token("educacao", "AREA")));
            
        Token tokenGestao = tokenRepository.findByNome("gestao")
            .orElseGet(() -> tokenRepository.save(new Token("gestao", "SKILL")));
        
        // Usuário 1 - JOÃO (IGUAL ANTERIOR)
        if (usuarioRepository.findByEmail("resolvedor@startup.com").isEmpty()) {
            Usuario joao = new Usuario("resolvedor@startup.com", "João Startup", TipoUsuario.RESOLVEDOR);
            joao = usuarioRepository.save(joao);
            
            joao.getTokens().add(new UsuarioToken(joao, tokenIA, 1.5));
            joao.getTokens().add(new UsuarioToken(joao, tokenDev, 1.2));
            joao.getTokens().add(new UsuarioToken(joao, tokenBlockchain, 1.3));
            
            usuarioRepository.save(joao);
        }
        
        // ADICIONAR NOVOS USUÁRIOS
        if (usuarioRepository.findByEmail("mobile@dev.com").isEmpty()) {
            Usuario ana = new Usuario("mobile@dev.com", "Ana Mobile Expert", TipoUsuario.RESOLVEDOR);
            ana = usuarioRepository.save(ana);
            
            ana.getTokens().add(new UsuarioToken(ana, tokenMobile, 1.8));
            ana.getTokens().add(new UsuarioToken(ana, tokenEducacao, 1.5));
            ana.getTokens().add(new UsuarioToken(ana, tokenDev, 1.3));
            
            usuarioRepository.save(ana);
        }
        
        if (usuarioRepository.findByEmail("gestor@agil.com").isEmpty()) {
            Usuario pedro = new Usuario("gestor@agil.com", "Pedro Agile Coach", TipoUsuario.ORGANIZADOR);
            pedro = usuarioRepository.save(pedro);
            
            pedro.getTokens().add(new UsuarioToken(pedro, tokenGestao, 2.0));
            pedro.getTokens().add(new UsuarioToken(pedro, tokenDev, 1.1));
            
            usuarioRepository.save(pedro);
        }
        
        if (usuarioRepository.findByEmail("blockchain@health.com").isEmpty()) {
            Usuario sofia = new Usuario("blockchain@health.com", "Sofia Blockchain Health", TipoUsuario.TALENTO);
            sofia = usuarioRepository.save(sofia);
            
            sofia.getTokens().add(new UsuarioToken(sofia, tokenBlockchain, 1.9));
            sofia.getTokens().add(new UsuarioToken(sofia, tokenSaude, 1.7));
            
            usuarioRepository.save(sofia);
        }
        
        System.out.println("=== DADOS INICIAIS CRIADOS (4 usuários) ===");
    }
}