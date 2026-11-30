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

## Modelo de dados

### Tabelas

| Tabela | Entidade | Descrição | Colunas principais |
| --- | --- | --- | --- |
| `users` | `Users` | Usuário da aplicação | `id` (UUID, PK), `name` |
| `category` | `Category` | Categoria de tarefas | `id` (PK), `title`, `description`, `user_id` (FK) |
| `task` | `Task` | Tarefa da rotina | `id` (PK), `title`, `description`, `status`, `user_id` (FK), `category_id` (FK) |
| `credential` | `Credential` | Credencial de login | `id` (PK), `identifier`, `provider`, `user_id` (FK) |
| `passHash` | `PassHash` | Hash da senha do usuário | `user_id` (PK/FK), `hash` |
| `refreshToken` | `RefreshToken` | Token de renovação de sessão | `id` (PK), `refreshHash`, `status`, `user_id` (FK) |
| `role` | `Role` | Papel/perfil de acesso | `slug` (PK), `name` |
| `permission` | `Permission` | Permissão de acesso | `slug` (PK), `name` |
| `userRole` | `UserRole` | Associação usuário ↔ papel | `user_id` (PK/FK), `role_id` (PK/FK) |
| `rolesPermissions` | `RolePermission` | Associação papel ↔ permissão | `id` (PK), `role_id` (FK), `permission_id` (FK) |

Todas as tabelas possuem `created_at`, `updated_at` e `deleted_at` (soft delete).

### Relacionamentos

| Origem | Destino | Cardinalidade | Chave estrangeira |
| --- | --- | --- | --- |
| `users` | `category` | 1 : N | `category.user_id` → `users.id` |
| `users` | `task` | 1 : N | `task.user_id` → `users.id` |
| `category` | `task` | 1 : N | `task.category_id` → `category.id` |
| `users` | `credential` | 1 : N | `credential.user_id` → `users.id` |
| `users` | `passHash` | 1 : 1 | `passHash.user_id` → `users.id` |
| `users` | `refreshToken` | 1 : N | `refreshToken.user_id` → `users.id` |
| `users` | `role` | N : N (via `userRole`) | `userRole.user_id` / `userRole.role_id` |
| `role` | `permission` | N : N (via `rolesPermissions`) | `rolesPermissions.role_id` / `rolesPermissions.permission_id` |

### Enums

| Enum | Valores | Usado em |
| --- | --- | --- |
| `EnumStatus` | `ativo`, `inativo` | `refreshToken.status` |
| `EnumStatusTask` | `incompleta`, `concluida` | `task.status` |
