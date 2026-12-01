# Luyr

![Status](https://img.shields.io/badge/status-descontinuado-red)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.3-6DB33F?logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-23-ED8B00?logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-green)

> ⚠️ **Este projeto foi descontinuado.** O tema do TCC mudou e este trabalho
> não foi concluído: o projeto está **realmente incompleto** e não recebe mais
> atualizações, correções de bugs nem suporte. Este repositório permanece
> público apenas como referência e material de estudo.

API REST de uma loja de roupas, desenvolvida como TCC do curso de Informática do IFPR.
Ela gerencia clientes, endereços, produtos, carrinhos de compras e pedidos.

**O projeto está incompleto.** Faltam funcionalidades esperadas de um e-commerce e
ele não tem pretensão de ser uma aplicação pronta para produção. Serve para estudar
Spring Boot, JPA e boas práticas de organização de código.

## Stack

| Camada | Tecnologia |
| --- | --- |
| Framework | Spring Boot 3.4.3 |
| Linguagem | Java 23 |
| Persistência | Spring Data JPA + Hibernate |
| Banco | PostgreSQL |
| Validação | Bean Validation (`spring-boot-starter-validation`) |
| Senhas | BCrypt (`spring-security-crypto`) |
| Build | Maven |

## Estrutura

O código é organizado por domínio. Cada pacote segue o mesmo padrão:
`controller` → `service` → `repository`, com `model` (entidade), `dto` e `mapper`.

```
src/main/java/com/luyr/Luyr/
├── Address/        # endereços
├── Cart/           # carrinhos
├── CartItem/       # itens do carrinho
├── Client/         # clientes
├── Order/          # pedidos
├── Product/        # produtos
└── common/
    ├── enums/        # ProductCategory, OrderStatus
    ├── exceptions/   # erros 404, 409, 400
    ├── handler/      # tratamento global de exceções
    ├── response/     # formato padrão de resposta de erro
    └── util/         # HashUtil (BCrypt)
```

### Tabelas

| Tabela | Entidade |
| --- | --- |
| `tb_clients` | Cliente |
| `tb_addresses` | Endereço |
| `tb_products` | Produto |
| `tb_carts` | Carrinho |
| `tb_cart_items` | Item do carrinho |
| `tb_orders` | Pedido |

As tabelas são criadas/atualizadas automaticamente pelo Hibernate
(`spring.jpa.hibernate.ddl-auto=update`).

## Como rodar

### Pré-requisitos

- JDK 23 ou superior
- PostgreSQL rodando em `localhost:5432`
- Maven (ou use o wrapper `./mvnw`)

### 1. Crie o banco

```sql
CREATE DATABASE luyr;
```

### 2. Configure a senha

A senha do banco **não fica no repositório**. Escolha uma das opções:

**Opção A — arquivo local (recomendado):** crie `config/application.properties`
(o diretório `config/` está no `.gitignore`) com:

```properties
spring.datasource.password=sua_senha
```

**Opção B — variável de ambiente:**

```bash
DB_PASSWORD=sua_senha ./mvnw spring-boot:run
```

### 3. Suba a aplicação

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:5000`.

## Endpoints

Todos os recursos seguem o padrão `/{recurso}/get`, `/{recurso}/new`,
`/{recurso}/edit/{id}` e `/{recurso}/remove/{id}`.

### Produtos — `/products`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/products/get` | Lista todos. Filtros: `?category=`, `?sku=` |
| GET | `/products/get/{id}` | Busca por id |
| POST | `/products/new` | Cria (201 + `Location`) |
| PUT | `/products/edit/{id}` | Atualiza (campos omitidos são mantidos) |
| DELETE | `/products/remove/{id}` | Remove por id |
| DELETE | `/products/remove/sku/{sku}` | Remove por SKU |

### Clientes — `/clients`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/clients/get` | Lista todos. Filtro: `?cpf=` |
| GET | `/clients/get/{id}` | Busca por id |
| POST | `/clients/new` | Cria (201 + `Location`) |
| PUT | `/clients/edit/{id}` | Atualiza |
| DELETE | `/clients/remove/{id}` | Remove por id |
| DELETE | `/clients/remove/cpf/{cpf}` | Remove por CPF |

### Endereços — `/addresses`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/addresses/get` | Lista todos. Filtro: `?clients=all\|{id}` |
| GET | `/addresses/get/{id}` | Busca por id |
| POST | `/addresses/new/{id}` | Cria para o cliente `{id}` (201 + `Location`) |

### Carrinhos — `/carts`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/carts/get` | Lista todos. Filtro: `?client=all\|{id}` |
| GET | `/carts/get/{id}` | Busca por id |
| POST | `/carts/new` | Cria (201 + `Location`) |
| DELETE | `/carts/remove/{id}` | Remove |

### Itens do carrinho — `/cart-items`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/cart-items/get` | Filtros: `?carts=\|{id}`, `?products=\|{id}` |
| POST | `/cart-items/new` | Adiciona item (201 + `Location`) |
| DELETE | `/cart-items/remove/{cartId}/{productId}` | Remove o item |

### Pedidos — `/orders`

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/orders/get` | Lista todos |
| GET | `/orders/get/{id}` | Busca por id |
| GET | `/orders/get/client/{id}` | Lista pedidos de um cliente |
| POST | `/orders/new` | Finaliza o carrinho em pedido (201 + `Location`) |
| DELETE | `/orders/remove/{id}` | Remove |

### Exemplo

```bash
curl -X POST http://localhost:5000/products/new \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Camiseta Oversized",
    "price": 79.90,
    "size": "M",
    "category": "CAMISETA",
    "sku": "CAM-001-M",
    "stock": 50,
    "description": "Camiseta 100% algodão",
    "images": ["https://example.com/camiseta.jpg"]
  }'
```

Resposta:

```json
{
  "id": 1,
  "name": "Camiseta Oversized",
  "price": 79.90,
  "size": "M",
  "category": "CAMISETA",
  "sku": "CAM-001-M",
  "stock": 50,
  "description": "Camiseta 100% algodão",
  "images": ["https://example.com/camiseta.jpg"]
}
```

## Licença

Distribuído sob a licença [MIT](LICENSE).
