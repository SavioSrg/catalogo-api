# catalogo-api
API REST de catálogo de produtos e categorias (Java 21, Spring Boot 4, PostgreSQL, Flyway, Spring Data JPA).

## Como rodar
Pré-requisitos: JDK 21 e Docker.
1. Copie `.env.example` para `.env` e preencha usuário, senha e nome do banco.
2. `docker compose up -d` (sobe o PostgreSQL)
3. `./mvnw spring-boot:run` (API em http://localhost:8081; as migrations do Flyway rodam sozinhas)

## Endpoints

### Produtos
| Método | Rota | Descrição | Sucesso | Erros |
|---|---|---|---|---|
| GET | /produtos?ativo=true&page=0&size=10 | Lista paginada | 200 | |
| GET | /produtos/{id} | Busca por id | 200 | 404 |
| POST | /produtos | Cria | 201 + Location | 400 |
| PUT | /produtos/{id} | Atualiza | 200 | 400, 404 |
| DELETE | /produtos/{id} | Desativa (soft delete) | 204 | 404 |

### Categorias
| Método | Rota | Descrição | Sucesso | Erros |
|---|---|---|---|---|
| GET | /categorias?page=0&size=10 | Lista paginada | 200 | |
| GET | /categorias/{id} | Busca por id | 200 | 404 |
| POST | /categorias | Cria | 201 + Location | 400, 409 (nome repetido) |
| PUT | /categorias/{id} | Atualiza | 200 | 400, 404, 409 (nome repetido) |
| DELETE | /categorias/{id} | Remove | 204 | 404, 409 (há produtos vinculados) |

## Decisões
- DTOs em `record`; a entidade não é exposta na API.
- Produto tem exclusão lógica (`ativo = false`); Categoria tem exclusão física, bloqueada com 409 enquanto houver produtos vinculados.
- Erros: 404 para recurso inexistente, 409 para conflito (nome repetido, categoria com produtos), 400 para validação (Bean Validation).
- Schema versionado com Flyway; `ddl-auto=validate`.

## Documentos
- `docs/seed.sql` e `docs/consultas.sql`: dados de exemplo e consultas.
- `docs/<arquivo-do-insomnia>.json`: coleção do Insomnia com as requisições.

## Próximos passos
Relacionamento entre Produto e Categoria na JPA, tratamento global de erros, testes automatizados, Spring Security + JWT.