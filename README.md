# SPRING-GESTAO-VAGAS

API para gestão de vagas, com foco inicial em **candidatos**. Backend em **Spring Boot 3**, Java 21, persistência com **JPA/H2**.

---

## Qual modelo arquitetural?

O projeto **não** segue DDD completo nem Clean Architecture pura. A combinação real é:

| Abordagem | Papel no projeto |
|-----------|------------------|
| **API REST** | Estilo de exposição: recursos (`/api/v1/candidates`), verbos HTTP, JSON, códigos de status (200, 400, 409). Não é REST nível Richardson (sem HATEOAS, sem hypermedia). |
| **Arquitetura em camadas (Layered)** | Fluxo clássico: interface → aplicação/negócio → persistência. |
| **Domain Model (modelo de domínio)** | Regras e validações no objeto `Candidate`, separado do banco. |
| **Inspiração em DDD (parcial)** | Módulo por contexto (`candidates`), domínio ≠ entidade JPA, adapter entre camadas, exceção de negócio (`UserAlreadyExists`). Sem agregados formais, value objects, eventos de domínio nem repositório definido no domínio. |
| **Monólito modular** | Um deploy, vários módulos de negócio isolados por pacote (candidatos hoje; vagas/empresas no futuro). |

**Resumo em uma frase:** monólito modular com **API REST** e **arquitetura em camadas**, usando **modelo de domínio** com alguns padrões táticos de **DDD**, sem adotar DDD estratégico por completo.

---

## Camadas e responsabilidades

Visão conceitual — o que cada camada faz, não onde o arquivo fica.

```
┌─────────────────────────────────────────────────────────────┐
│  API REST (interface)                                       │
│  Controller + DTOs (Request/Response)                       │
│  • Recebe HTTP, valida entrada (@Valid)                     │
│  • Não contém regra de negócio                              │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│  Aplicação / negócio (Service)                              │
│  • Orquestra o caso de uso (ex.: criar candidato)           │
│  • Monta o domínio, checa duplicidade, chama persistência   │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│  Domínio (Model)                                            │
│  Candidate — regras nos setters, sem JPA                    │
│  • Adapter converte domínio ↔ entidade de persistência      │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│  Infraestrutura (Persistence)                               │
│  Entity JPA + Repository                                    │
│  • Espelha tabela; acesso via Spring Data                    │
└─────────────────────────────────────────────────────────────┘

        ┌──────────────────────────────────────┐
        │  Cross-cutting: Exception Handler   │
        │  Erros HTTP padronizados (400, 409)  │
        └──────────────────────────────────────┘
```

### Dupla validação (proposital hoje)

1. **DTO** — Bean Validation na borda da API (formato, campos obrigatórios, `@Email`).
2. **Domínio** — `Candidate` valida regras de negócio nos setters (tamanhos, obrigatoriedade).

### Separação domínio × persistência

| Conceito | Função |
|----------|--------|
| `Candidate` | Modelo de domínio — regras de negócio. |
| `CandidateEntity` | Modelo de persistência — mapeamento JPA/tabela. |
| `CandidateAdapter` | Traduz entre os dois — evita acoplar domínio ao Hibernate. |

Isso é um padrão comum em projetos que **se aproximam do DDD tático**, sem implementar todo o bounded context com agregados e repositórios no núcleo do domínio.

---

## REST na prática

| Aspecto | Como está |
|---------|-----------|
| Recursos | `/api/v1/candidates` |
| Verbos | `POST` para criação |
| Representação | JSON |
| Erros | 400 (validação), 409 (conflito — já existe), 200 (sucesso) |
| Versionamento | Prefixo `/api/v1` na URL |

---

## Tecnologias

Java 21 · Spring Boot 3.5 · Spring Web · Spring Data JPA · Hibernate · H2 · Lombok · Bean Validation · Gradle

---

## Como executar

```bash
./gradlew bootRun
```

Windows: `gradlew.bat bootRun` · Testes: `./gradlew test`

**Endpoint atual:** `POST /api/v1/candidates` — cria candidato.
