# API Rotina

Projeto de aprendizado de **Java 21** com **Spring Boot 4.1.1**. Trata-se de uma API REST para gerenciamento de rotinas (usuários, categorias e tarefas), com persistência em **PostgreSQL**, sessões em **Redis** e autenticação via **Keycloak**.

## Como executar

### Pré-requisitos

- JDK 21
- Docker e Docker Compose

### 1. Configure as variáveis de ambiente

O projeto usa arquivos `.env` separados por serviço (`.env`, `.env.database`, `.env.database.keycloak`, `.env.keycloak` e `.env.red`). Use o [`.env.example`](./.env.example) como modelo: ele reúne todas as variáveis em blocos, um para cada arquivo. Crie cada arquivo `.env*` copiando apenas o bloco correspondente e substituindo os valores `<...>` pelos seus.

Os arquivos `.env` reais são ignorados pelo Git e **nunca devem ser versionados**.

### 2. Suba a infraestrutura

```bash
docker compose up -d
```

Isso inicia PostgreSQL, Redis e Keycloak definidos no `compose.yaml`.

### 3. Execute a aplicação

```bash
./mvnw spring-boot:run
```

As migrações do banco são aplicadas automaticamente pelo Flyway na inicialização.

A API estará disponível em `http://localhost:8080`, e a documentação interativa em `http://localhost:8080/swagger-ui.html`.

### 4. (Opcional) Executar os testes

```bash
./mvnw test
```
