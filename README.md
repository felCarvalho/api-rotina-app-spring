# API Rotina

Projeto de aprendizado de **Java 21** com **Spring Boot 4.1.1**, construído como uma API REST para gerenciamento de rotinas (usuários, categorias e tarefas), com autenticação via Keycloak, sessões em Redis e persistência em PostgreSQL.

> Este repositório tem fins **educacionais**: cada pacote e tecnologia representa um conceito estudado ao longo do aprendizado.

---

## Stack

| Camada | Tecnologia |
| --- | --- |
| Linguagem | Java 21 |
| Framework | Spring Boot 4.1.1 |
| Web | Spring Web MVC |
| Persistência | Spring Data JPA + Hibernate |
| Banco de dados | PostgreSQL |
| Migrações | Flyway |
| Cache/Sessão | Spring Data Redis |
| Segurança | Spring Security + OAuth2 (Client/Resource Server) + Keycloak |
| Documentação de API | SpringDoc OpenAPI (Swagger UI) |
| Organização | Spring Modulith |
| Infraestrutura local | Docker Compose |
| Produtividade | Spring Boot DevTools |
| Build | Maven (Wrapper) |

---

## Arquitetura

O projeto adota **organização modular por feature** (package-by-feature): cada domínio concentra seus controllers, entidades e, futuramente, services, repositories e DTOs.

```mermaid
flowchart LR
    Client[Cliente HTTP] --> Controller[Controllers<br/>verify/*]
    Controller --> Service[Services<br/>(a implementar)]
    Service --> Repository[Repositories<br/>(a implementar)]
    Repository --> Entity[Entidades JPA]
    Entity --> DB[(PostgreSQL)]
    Service --> Session[Session<br/>Redis]
    Controller --> Security[Spring Security / Keycloak]
```

### Módulos

- **`auth`** — credenciais, hash de senha, refresh tokens, papéis e permissões.
- **`user`** — usuário da aplicação.
- **`category`** — categorias de tarefas.
- **`task`** — tarefas da rotina.
- **`shared`** — código transversal: `BaseEntity`, enums e sessão Redis.

---

## Estrutura de pastas

```text
src/main/java/com/rotina/app
├── AppApplication.java
├── auth
│   ├── controller/      # VerifyAuth
│   ├── dto/             # (a implementar)
│   ├── entity/          # Credential, PassHash, RefreshToken, Role, RolePermission, UserRole, Permission
│   ├── repository/      # (a implementar)
│   └── service/         # (a implementar)
├── category
│   ├── controller/      # VerifyCategory
│   └── entity/          # Category
├── task
│   ├── controller/      # VerifyTask
│   └── entity/          # Task
├── user
│   ├── controller/      # VerifyUser
│   └── entity/          # Users
└── shared
    ├── Enum/            # EnumStatus, EnumStatusTask
    ├── baseEntity/      # BaseEntity
    └── session/         # Session (Redis)

src/main/resources
├── application.yaml     # configuração local (fora do versionamento)
├── db/migration/        # V1__migrationInitial.sql, V2_migrationsAlter.sql
├── static/
└── templates/
```

---

## Modelo de dados

```mermaid
erDiagram
    USERS ||--o{ CATEGORY : possui
    USERS ||--o{ TASK : possui
    USERS ||--o{ CREDENTIAL : possui
    USERS ||--|| PASSHASH : possui
    USERS ||--o{ REFRESHTOKEN : possui
    USERS ||--o{ USERROLE : recebe
    ROLE ||--o{ USERROLE : define
    ROLE ||--o{ ROLEPERMISSION : agrupa
    PERMISSION ||--o{ ROLEPERMISSION : pertence
    CATEGORY ||--o{ TASK : agrupa

    USERS {
        uuid id PK
        string name
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
    }
    CATEGORY {
        uuid id PK
        string title
        string description
        uuid user_id FK
    }
    TASK {
        uuid id PK
        string title
        string description
        string status
        uuid user_id FK
        uuid category_id FK
    }
    CREDENTIAL {
        uuid id PK
        string identifier
        string provider
        uuid user_id FK
    }
    PASSHASH {
        uuid user_id PK
        string hash
    }
    REFRESHTOKEN {
        uuid id PK
        string refreshHash
        string status
        uuid user_id FK
    }
    ROLE {
        string slug PK
        string name
    }
    PERMISSION {
        string slug PK
        string name
    }
    USERROLE {
        uuid user_id PK
        string role_id PK
    }
    ROLEPERMISSION {
        uuid id PK
        string role_id FK
        string permission_id FK
    }
```

### Enums

- **`EnumStatus`**: `ativo`, `inativo` — usado em `RefreshToken`.
- **`EnumStatusTask`**: `incompleta`, `concluida` — usado em `Task`.

### Convenções

- `BaseEntity` fornece `id` (UUID), `created_at`, `updated_at` e `deleted_at` (soft delete).
- Migrações versionadas em `src/main/resources/db/migration`.

---

## Pré-requisitos

- **JDK 21**
- **Docker** e **Docker Compose**
- Maven Wrapper (já incluído no repositório: `./mvnw`)

---

## Configuração

A aplicação lê as configurações de `src/main/resources/application.yaml` e de variáveis de ambiente. **Nenhum segredo real é versionado** — use variáveis de ambiente ou um arquivo `.env` local (ignorado pelo Git).

### Serviços do `compose.yaml`

| Serviço | Descrição |
| --- | --- |
| `postgres_backend` | Banco PostgreSQL da aplicação |
| `postgres_keycloak` | Banco PostgreSQL do Keycloak |
| `keycloak` | Servidor de identidade (modo `start-dev`) |
| `redis` | Cache/sessões com autenticação por senha |

### Variáveis de ambiente esperadas

Crie os arquivos `.env*` localmente com valores próprios. Exemplo de chaves (preencha com seus valores):

```dotenv
# .env
POSTGRES_PORT_DB_BACKEND=<porta>
POSTGRES_PORT_DB_KEYCLOAK=<porta>
PORT_KEYCLOAK=<porta>
REDIS_PORT=<porta>
REDIS_PASSWORD=<senha>

# .env.database
POSTGRES_DB=<banco>
POSTGRES_USER=<usuario>
POSTGRES_PASSWORD=<senha>
POSTGRES_HOST=<host>
POSTGRES_URL=<url-jdbc>

# .env.keycloak
KC_DB=<banco>
KC_DB_URL=<url-jdbc>
KC_DB_USERNAME=<usuario>
KC_DB_PASSWORD=<senha>
KC_BOOTSTRAP_ADMIN_USERNAME=<admin>
KC_BOOTSTRAP_ADMIN_PASSWORD=<senha>

# .env.red
REDIS_URL=<url-redis>
```

Chaves relevantes consumidas pela aplicação (via `application.yaml`):

- `POSTGRES_URL`, `POSTGRES_USER`, `POSTGRES_PASSWORD`
- `REDIS_URL`, `REDIS_PASSWORD`
- Configuração OAuth2 do cliente Keycloak (`client-id` / `client-secret`) — defina localmente, **não versione**.

> **Nunca** faça commit de `.env`, `application.yaml` ou de credenciais. Ambos já estão no `.gitignore`.

---

## Como executar

1. **Subir a infraestrutura:**

   ```bash
   docker compose up -d
   ```

2. **Executar a aplicação:**

   ```bash
   ./mvnw spring-boot:run
   ```

3. **Migrações:** aplicadas automaticamente pelo Flyway na inicialização.

4. **Documentação interativa da API (Swagger UI):**

   ```text
   http://localhost:8080/swagger-ui.html
   ```

5. **Executar testes:**

   ```bash
   ./mvnw test
   ```

> Observação: o Spring Boot Docker Compose está desabilitado em `application.yaml` (`spring.docker.compose.enabled=false`); suba os serviços manualmente como acima.

---

## Endpoints atuais

Os controllers atuais são **stubs de verificação** (retornam `true`), usados para exercitar o roteamento:

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/verify/auth/credentials/check/{identifier}` | Verifica identificador de credencial |
| `GET` | `/verify/user/username/check/{name}` | Verifica nome de usuário |
| `GET` | `/verify/category/title/check/{title}` | Verifica título de categoria |
| `GET` | `/verify/task/title/check/{title}` | Verifica título de tarefa |

A especificação OpenAPI é gerada automaticamente pelo SpringDoc.

---

## Roadmap de aprendizado

### Concluído

- [x] Estrutura modular por feature
- [x] Entidades JPA e relacionamentos
- [x] Enums de domínio e `BaseEntity` com soft delete
- [x] Migrações Flyway (`V1`, `V2`)
- [x] Infraestrutura Docker Compose (PostgreSQL, Redis, Keycloak)
- [x] Wrapper de sessão em Redis (`Session`)
- [x] Controllers de verificação
- [x] Configuração de SpringDoc OpenAPI

### Próximos passos

- [ ] Repositories (Spring Data JPA)
- [ ] Services com regras de negócio
- [ ] DTOs de entrada/saída e validação (Bean Validation)
- [ ] Controllers CRUD de `user`, `category`, `task`
- [ ] Integração completa de segurança com Keycloak (OAuth2)
- [ ] Uso de sessões Redis para tokens/refresh
- [ ] Tratamento global de exceções
- [ ] Testes de unidade e integração

---

## Pontos de atenção

- `PassHash`, `RefreshToken` e `UserRole` usam `@Id` sobre associações `@ManyToOne`; vale revisar o mapeamento (por exemplo, chaves compostas com `@EmbeddedId`/`@IdClass`).
- A migração `V2_migrationsAlter.sql` recria tabelas já criadas na `V1`; em um banco existente isso pode gerar conflito — avalie consolidar ou usar `IF NOT EXISTS`.
- Os arquivos `application.yaml` e `HELP.md` estão no `.gitignore`; ajuste conforme a estratégia de configuração do projeto.

---

## Referências

- [Spring Boot — Documentação](https://docs.spring.io/spring-boot/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [Spring Data Redis](https://docs.spring.io/spring-data/redis/reference/)
- [Flyway](https://documentation.red-gate.com/flyway)
- [Spring Modulith](https://docs.spring.io/spring-modulith/reference/)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [Keycloak](https://www.keycloak.org/documentation)
