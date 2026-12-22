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
| POST | /produtos | Cria | 201 + Location | 400, 409 (SKU repetido) |
| PUT | /produtos/{id} | Atualiza | 200 | 400, 404, 409 (SKU de outro produto) |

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
- Erros: 404 para recurso inexistente, 409 para conflito (nome ou SKU repetido, categoria com produtos), 400 para validação (Bean Validation).
- SKU único: checagem prévia (`existsBySku` no POST, `existsBySkuAndIdNot` no PUT) devolve 409 com mensagem; a constraint `UNIQUE` do banco é a garantia final. Duas requisições simultâneas com o mesmo SKU ainda podem terminar em 500, até o tratamento global de erros.
- A listagem de produtos carrega a categoria com `@EntityGraph` para evitar o N+1 (medido no log com o seed: de 4 consultas para 1).

## Verificação
Casos testados manualmente no Insomnia: POST com SKU novo (201) e repetido (409); PUT com o próprio SKU (200) e com o SKU de outro produto (409). Testes automatizados ainda não existem (próximo marco).

## Documentos
- `docs/seed.sql` e `docs/consultas.sql`: dados de exemplo e consultas.
- `docs/insomnia-v5.yaml`: coleção do Insomnia com as requisições.

## Próximos passos
Tratamento global de erros, testes automatizados, Spring Security + JWT.