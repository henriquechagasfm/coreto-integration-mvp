# CORETO - Sistema de Integração de Editais

Sistema MVP desenvolvido em Java Spring Boot para automatizar a captação, normalização e matchmaking de editais e desafios de fontes externas governamentais e privadas.

## 🚀 Instalação e Execução

### Pré-requisitos
- Java 21+ LTS 
- PostgreSQL
- Maven 3.6+
- Spring Boot 3.5.5
- Mockoon Desktop

### 1. Setup PostgreSQL
```bash
# Criar banco de dados
createdb -p 5433 coreto

# OU via psql
psql -p 5433 -U postgres
CREATE DATABASE coreto;
\q
```

### 2. Setup Mockoon (API Externa)
  Aplicação para criação de mockApis, que simulam API's externas.
1. **Download**: https://mockoon.com/download/
2. **Abrir** Mockoon Desktop
3. **Criar** novo ambiente na porta **3001**
4. **Adicionar** endpoint: `GET /api/licitacoes`
5. **Configurar** response body:

```json
{
  "data": [
    {
      "id": "LIC-2025-001",
      "titulo": "Sistema de IA para Governo Digital",
      "descricao": "desenvolvimento inteligencia artificial blockchain governo digital modernização",
      "valor": 2500000.00,
      "dataFechamento": "2025-12-31",
      "orgao": "Ministério da Gestão e da Inovação",
      "url": "https://comprasgovernamentais.gov.br/licitacao/2025-001"
    },
    {
      "id": "LIC-2025-002", 
      "titulo": "Infraestrutura Tecnológica em Saúde",
      "descricao": "blockchain iot hospitais rastreamento medicamentos saude tecnologia",
      "valor": 1800000.00,
      "dataFechamento": "2025-11-15",
      "orgao": "Ministério da Saúde", 
      "url": "https://comprasgovernamentais.gov.br/licitacao/2025-002"
    },
    {
      "id": "LIC-2025-003",
      "titulo": "Plataforma de Educação Digital",
      "descricao": "desenvolvimento mobile web educacao digital ensino tecnologia inovacao",
      "valor": 1200000.00,
      "dataFechamento": "2025-10-30",
      "orgao": "Ministério da Educação",
      "url": "https://comprasgovernamentais.gov.br/licitacao/2025-003"
    }
  ]
}
```

6. **Iniciar** servidor Mockoon

### 3. Executar Aplicação
```bash
# Compilar projeto
./mvnw clean compile

# Executar aplicação
./mvnw spring-boot:run

# Verificar se subiu
curl http://localhost:8080/actuator/health
```

### 4. Teste Completo do Sistema
```bash
# 1. Login para obter JWT token
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@coreto.gov.br","password":"123456"}'

# Resposta: {"token":"eyJhbGciOiJIUzI1NiJ9...","message":"Login realizado com sucesso"}

# 2. Executar integração com API externa (usar token obtido)
curl -X POST http://localhost:8080/api/integracao/executar \
  -H "Authorization: Bearer SEU_TOKEN_AQUI"

# 3. Verificar oportunidades capturadas
curl http://localhost:8080/api/oportunidades \
  -H "Authorization: Bearer SEU_TOKEN_AQUI"

# 4. Testar matchmaking
curl http://localhost:8080/api/matchmaking/usuario/1/top-matches?limite=3 \
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

### 5. Executar Testes
```bash
# Rodar todos os testes
./mvnw test

# Testes específicos
./mvnw test -Dtest=OportunidadeRepositoryTest
./mvnw test -Dtest=NormalizacaoServiceTest
```

## 📋 Dependências Principais

### Maven Dependencies (pom.xml)
- **Spring Boot Starter Web** (3.5.5)
- **Spring Boot Starter Data JPA** 
- **Spring Boot Starter Security**
- **Spring Boot Starter WebFlux** (para WebClient)
- **PostgreSQL Driver** (runtime)
- **H2 Database** (escopo de teste)
- **JJWT** (0.11.5) - JWT implementation
- **Spring Boot Starter Test** (escopo de teste)

### Configurações de Banco
```properties
# application.properties
spring.datasource.url=jdbc:postgresql://localhost:5433/coreto
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

## 🎯 O que o Sistema Faz

O CORETO resolve o problema de **dispersão de oportunidades** automatizando:

1. **Captação Automática**: Busca editais de múltiplas fontes a cada 30 minutos
2. **Normalização Inteligente**: Converte formatos diversos em estrutura única
3. **Tokenização**: Extrai palavras-chave para criar "impressão digital" das oportunidades  
4. **Matchmaking**: Conecta usuários às melhores oportunidades baseado em compatibilidade

### Tipos de Usuários
- **RESOLVEDOR**: Startups/empresas que oferecem soluções
- **ORGANIZADOR**: Entidades que lançam desafios/editais
- **TALENTO**: Profissionais individuais

## 🏗️ Arquitetura do Sistema

```
┌─────────────────┐    ┌──────────────────┐    ┌─────────────────┐
│   APIs Externas │    │   Normalização   │    │   PostgreSQL    │
│                 │────▶│   + Tokenização  │────▶│   + Matchmaking │
│ Portal Compras  │    │                  │    │                 │
│ CNPq, FINEP     │    └──────────────────┘    └─────────────────┘
│ Mockoon (dev)   │              │                       │
└─────────────────┘              ▼                       ▼
                          ┌──────────────┐        ┌─────────────┐
                          │  Scheduler   │        │  Frontend   │
                          │  (30 min)    │        │  APIs REST  │
                          └──────────────┘        └─────────────┘
```

### Fluxo de Integração

**Etapa 1: Captação**
- Scheduler executa automaticamente a cada 30 minutos
- `PortalComprasClient` conecta com API externa (Mockoon simula Portal de Compras)
- Coleta dados em formato JSON bruto

**Etapa 2: Normalização**
- `NormalizacaoService` identifica campos equivalentes entre APIs
- Converte diferentes formatos de data, valor, texto
- Valida dados mínimos obrigatórios (título + data)
- Evita duplicatas via identificador externo

**Etapa 3: Tokenização**
- `TokenizacaoService` analisa título + descrição
- Extrai palavras-chave por categoria:
  - **TECNOLOGIA**: "ia", "blockchain", "mobile", "api"
  - **AREA**: "saude", "educacao", "sustentabilidade"  
  - **SKILL**: "desenvolvimento", "pesquisa", "gestao"
- Cria relacionamento `oportunidade_token`

**Etapa 4: Matchmaking**
- `MatchmakingService` compara tokens usuário vs oportunidade
- Calcula score ponderado (0.0 a 1.0)
- Ordena por compatibilidade: EXCELENTE (≥80%), BOM (≥60%), REGULAR (≥40%)

### Exemplo Prático

**Input da API Externa**:
```json
{
  "titulo": "Desenvolvimento de aplicativo mobile para saúde",
  "descricao": "ia machine learning mobile saude",
  "dataFechamento": "2025-12-31"
}
```

**Após Processamento**:
```java
Oportunidade {
  titulo: "Desenvolvimento de aplicativo mobile para saúde"
  tokens: ["mobile", "saude", "desenvolvimento", "ia"]
}
```

**Matchmaking com Usuário**:
```java
Usuario {
  nome: "João Developer"
  tipo: RESOLVEDOR
  tokens: ["mobile", "desenvolvimento", "ia", "blockchain"]
}

// Tokens comuns: ["mobile", "desenvolvimento", "ia"] = 3/4 tokens
// Score: 0.85 (EXCELENTE match)
```

## 📊 Principais Endpoints

### Autenticação
```bash
POST /api/auth/login           # Gerar JWT token
POST /api/auth/validate        # Validar token existente
```

### Oportunidades
```bash
GET /api/oportunidades              # Listar todas
GET /api/oportunidades/abertas      # Apenas não vencidas
GET /api/oportunidades/{id}         # Buscar por ID
```

### Integração
```bash
POST /api/integracao/executar       # Executar captura manual
GET /api/teste/mock                 # Testar dados mock
```

### Matchmaking
```bash
GET /api/matchmaking/usuario/{id}/oportunidades        # Matches para usuário
GET /api/matchmaking/oportunidade/{id}/candidatos      # Candidatos para edital
GET /api/matchmaking/usuario/{id}/top-matches          # Top 5 matches
```

## 🔧 Estrutura do Banco de Dados

### Entidades Principais
- **usuario**: 3 tipos (RESOLVEDOR, ORGANIZADOR, TALENTO)
- **token**: Palavras-chave categorizadas  
- **oportunidade**: Editais normalizados
- **usuario_token**: Perfil de competências do usuário
- **oportunidade_token**: Tags da oportunidade
- **fonte_integracao**: Configuração das APIs externas

### Relacionamentos
```sql
usuario → usuario_token ← token → oportunidade_token ← oportunidade
fonte_integracao → oportunidade
```

## 🧪 Executar Testes

```bash
# Todos os testes
./mvnw test

# Testes específicos
./mvnw test -Dtest=OportunidadeRepositoryTest
./mvnw test -Dtest=NormalizacaoServiceTest
./mvnw test -Dtest=JwtServiceTest
```

## 💡 Funcionalidades Implementadas

### Core Obrigatórias
- ✅ Integração automática com APIs REST externas
- ✅ Normalização de dados de múltiplas fontes
- ✅ Persistência PostgreSQL com relacionamentos
- ✅ Autenticação JWT segura
- ✅ Scheduler para execução periódica

### Extras Implementadas  
- ✅ Sistema de tokenização inteligente
- ✅ Matchmaking com score de compatibilidade
- ✅ Três tipos de usuários especializados
- ✅ Prevenção de duplicatas
- ✅ APIs REST completas para consulta
- ✅ Logs detalhados de execução

## 🔄 Próximos Passos

1. **Expansão de Fontes**: Integrar CNPq, FINEP, FAPESP reais
2. **IA Avançada**: Machine Learning para melhor extração de tokens
3. **Interface Web**: Frontend React para visualização
4. **Notificações**: WhatsApp/email para novos matches
5. **Analytics**: Dashboard de métricas de uso

## 🛠️ Configuração Avançada

### Variáveis de Ambiente
```bash
export DB_USER=postgres
export DB_PASSWORD=sua_senha
export JWT_SECRET=sua_chave_secreta_forte
```

### Logs
- Arquivo: `logs/coreto-integration.log`
- Nivel: DEBUG em desenvolvimento, WARN em produção
- Inclui rastreamento de execuções do scheduler

### Performance
- Timeout APIs: 30 segundos
- Retry automático: 3 tentativas  
- Pool de conexões: 10 conexões simultâneas
- Índices otimizados para consultas de matchmaking