# CORETO - Sistema de Integração de Editais

Sistema MVP desenvolvido em Java Spring Boot para automatizar a captação, normalização e matchmaking de editais e desafios de fontes externas governamentais e privadas.

## Visão Geral do Sistema

O CORETO resolve o problema de **dispersão de oportunidades** em múltiplas fontes, criando um ponto central que:
1. **Capta automaticamente** editais de diferentes APIs
2. **Normaliza** formatos diversos em estrutura única
3. **Extrai inteligência** através de tokenização
4. **Conecta** usuários às melhores oportunidades via matchmaking

## Arquitetura e Fluxo de Dados

┌─────────────────┐    ┌──────────────────┐    ┌─────────────────┐
│   APIs Externas │    │   Normalização   │    │   PostgreSQL    │
│                 ────▶│  + Tokenização   ────▶│   + Matchmaking │
│ Portal Compras  │    │                  │    │                 │
│ CNPq, FINEP     │    └──────────────────┘    └─────────────────┘
│ Mock (dev)      │              │                       │
└─────────────────┘              ▼                       ▼
┌──────────────┐        ┌─────────────┐
│  Scheduler   │        │  Frontend   │
│  (30 min)    │        │  APIs REST  │
└──────────────┘        └─────────────┘

## Principais Componentes e Lógica

### 1. **Sistema de Usuários com Tipos**

// Três tipos de usuários com diferentes propósitos:
enum TipoUsuario {
    RESOLVEDOR,   // Startups/empresas que oferecem soluções
    ORGANIZADOR,  // Entidades que lançam desafios/editais  
    TALENTO       // Profissionais individuais
}

Lógica: Cada tipo tem necessidades diferentes no matchmaking. Resolvedores buscam oportunidades para suas startups, Talentos procuram vagas/projetos, Organizadores precisam encontrar candidatos.

### 2. Sistema de Tokenização Inteligente

// Extrai e categoriza palavras-chave do conteúdo

Map<String, List<String>> CATEGORIAS_TOKENS = {
    "TECNOLOGIA": ["ia", "blockchain", "api", "mobile"],
    "AREA": ["saude", "educacao", "sustentabilidade"], 
    "SKILL": ["desenvolvimento", "pesquisa", "gestao"]
}

Lógica:
- Analisa título + descrição de editais
- Identifica automaticamente tecnologias, áreas e habilidades
- Cria "impressão digital" da oportunidade através de tokens
- Mesmo processo para perfis de usuários

### 3. Clientes de Integração
#### MockApiClient (Desenvolvimento)

// Simula dados de editais reais para desenvolvimento
List<JsonNode> buscarEditaisMock() {
    // Retorna editais ficcionais mas realistas
    // Permite desenvolvimento sem dependência de APIs externas
}

PortalComprasClient (Produção)

// Conecta com API real do Portal de Compras Governamentais
String BASE_URL = "https://comprasgovernamentais.gov.br/api/v1";
// Busca licitações abertas, processa paginação, trata erros

#### Fontes Planejadas:

- Portal de Compras: Licitações governamentais
- CNPq: Chamadas públicas de pesquisa
- FINEP: Editais de inovação
- FAPESP: Bolsas e auxílios de pesquisa

### 4. Serviço de Normalização
**Problema:** Cada API retorna dados em formato diferente:

// Portal Compras
{"titulo": "...", "prazoFinal": "31/12/2025", "orcamento": 1000000}

// CNPq  
{"name": "...", "deadline": "2025-12-31", "funding": "R$ 1.000.000,00"}

Solução: Normalização inteligente

class NormalizacaoService {
    // Busca título em múltiplos campos possíveis
    String[] camposTitulo = {"titulo", "title", "nome", "name", "assunto"};
    
    // Converte diferentes formatos de data
    List<DateTimeFormatter> DATE_FORMATTERS = [
        "yyyy-MM-dd", "dd/MM/yyyy", "dd-MM-yyyy"
    ];
    
    // Extrai valores monetários de strings formatadas
    BigDecimal normalizarValor(JsonNode dados) {
        // Remove "R$", ".", ",", converte para BigDecimal
    }
}

### 5. Algoritmo de Matchmaking

// Compara tokens entre usuário e oportunidade
Set<String> tokensComuns = tokensUsuario ∩ tokensOportunidade;

// Score ponderado considerando:
// - Relevância do token para o usuário (0.1 a 2.0)
// - Peso do token no sistema (ex: "IA" = 1.5, "gestao" = 1.0)
// - Quantidade de matches (diversidade)
double score = (pesoUsuario + pesoOportunidade) / 2.0 + bonusDiversidade;

**Níveis de Match:**

- EXCELENTE (≥80%): Fit quase perfeito
- BOM (≥60%): Forte compatibilidade
- REGULAR (≥40%): Compatibilidade parcial

### 6. Scheduler Automático

@Scheduled(fixedRate = 1800000) // 30 minutos
public void executarIntegracaoAutomatica() {
    // 1. Conecta com cada fonte externa
    // 2. Busca novos editais
    // 3. Normaliza os dados
    // 4. Extrai tokens automaticamente
    // 5. Salva no PostgreSQL
    // 6. Registra logs de execução
}

## Fluxo Completo de Integração

### Etapa 1: Captação
    APIs Externas → ApiClient → JSON bruto
        - Scheduler executa a cada 30min
        - Conecta simultaneamente com múltiplas fontes
        - Aplica timeout e retry em caso de falha
        - Coleta dados em formato JSON

### Etapa 2: Normalização

    JSON bruto → NormalizacaoService → Oportunidade padronizada

       - Identifica campos equivalentes entre diferentes APIs
       - Converte formatos (datas, valores, textos)
       - Valida dados mínimos obrigatórios
       - Evita duplicatas via identificador externos
### Etapa 3: Tokenização

    Oportunidade → TokenizacaoService → Tokens extraídos    

        - Analisa título + descrição + campos extras
        - Identifica palavras-chave por categoria
        - Cria relacionamento Oportunidade ↔ Token
        - Calcula relevância de cada token

### Etapa 4: Matchmaking

    Tokens Usuário + Tokens Oportunidade → MatchmakingService → Score compatibilidade

      -  Compara perfis de tokens
      -  Calcula score ponderado
      -  Ordena por relevância
      -  Retorna top matches

### Exemplo Prático
    Input (API Externa):

    {
    "title": "Desenvolvimento de aplicativo mobile para saúde",
    "deadline": "2025-12-31", 
    "budget": 500000,
    "area": "tecnologia em saude"
    }
#### Após Normalização:
    Oportunidade {
        titulo: "Desenvolvimento de aplicativo mobile para saúde"
        dataFechamento: LocalDate(2025, 12, 31)
        valor: BigDecimal(500000.00)
        tokens: ["mobile", "saude", "desenvolvimento", "tecnologia"]
        }
#### Matchmaking:
    Usuario {
    nome: "João Developer"
    tipo: RESOLVEDOR
    tokens: ["mobile", "desenvolvimento", "ia", "saude"]
    }

    // Tokens comuns: ["mobile", "saude", "desenvolvimento"] = 3/4 = 75%
    // Score final: 0.85 (EXCELENTE)

## Estrutura do banco
-- Hierarquia principal
    usuario → usuario_token ← token → oportunidade_token ← oportunidade

-- Rastreabilidade  
    fonte_integracao → oportunidade
    execucao_integracao → logs de cada rodada do scheduler

## Endpoints Principais
    # Dados base
GET /api/oportunidades              # Todas as oportunidades
GET /api/oportunidades/abertas      # Apenas não vencidas

# Integração
POST /api/integracao/executar       # Forçar busca manual
GET /api/teste/mock                 # Ver dados de exemplo

# Matchmaking  
GET /api/matchmaking/usuario/{id}/oportunidades     # Matches para usuário
GET /api/matchmaking/oportunidade/{id}/candidatos   # Candidatos para edital
GET /api/matchmaking/usuario/{id}/top-matches       # Top 5 matches

Próximos Passos de Uso

Rodar aplicação: ./mvnw spring-boot:run
Executar integração: POST /api/integracao/executar
Ver resultados: GET /api/oportunidades
Testar matchmaking: GET /api/matchmaking/usuario/1/oportunidades