# 📦 Sistema Estoque API

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de estoque de produtos, com persistência em **PostgreSQL**, arquitetura em camadas, validação de dados e tratamento global de exceções.

Este projeto faz parte da evolução do meu sistema de controle de estoque — que começou como uma aplicação CLI com armazenamento em CSV, migrou para Java puro com JDBC + PostgreSQL e agora foi estruturado como uma **API REST profissional** pronta para integração com qualquer front-end ou cliente HTTP.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot** (Spring Web, Spring Data JPA)
* **PostgreSQL** (executando via Docker)
* **Jakarta Validation** (`@Valid`, `@NotBlank`, `@Positive`, `@Min`)
* **Maven** (`./mvnw`)
* **Docker**

---

## 🏗️ Arquitetura do Projeto

A aplicação segue uma separação clara de responsabilidades em camadas:

* `controller/` — Endpoints REST e recebimento das requisições HTTP
* `service/` — Regras de negócio (nome duplicado, existência do ID)
* `repository/` — Interface Spring Data JPA para acesso ao banco de dados
* `model/` — Entidade `Produto` mapeada para a tabela no PostgreSQL
* `exception/` — Tratamento global de erros com `@RestControllerAdvice`

---

## 🚀 Instalação e Execução Local

### Pré-requisitos
* **Java 21+** instalado
* **Docker** em execução (para subir o banco PostgreSQL)
* **Git** instalado

### 1. Clone o repositório
    git clone https://github.com/Nicollas-Godinho-Dev/Sistema-Estoque-api.git
    cd Sistema-Estoque-api

### 2. Suba o banco de dados PostgreSQL com Docker
A aplicação está configurada para se conectar ao PostgreSQL na porta **5433**:

    docker run --name postgres-estoque -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=sistema_estoque -p 5433:5432 -d postgres

> **Dica:** Se o container `postgres-estoque` já existir e estiver parado, inicie com: `docker start postgres-estoque`

### 3. Execute a API
    ./mvnw spring-boot:run

A API estará rodando em: **http://localhost:8080**

*(O Hibernate cria/atualiza a tabela `produtos` automaticamente na inicialização.)*

---

## 📌 Endpoints da API

| Método | Endpoint | Descrição | Status de Sucesso |
| :--- | :--- | :--- | :--- |
| `POST` | `/produtos` | Cadastra um novo produto | `201 Created` |
| `GET` | `/produtos` | Lista todos os produtos | `200 OK` |
| `GET` | `/produtos/{id}` | Busca um produto pelo ID | `200 OK` |
| `PUT` | `/produtos/{id}` | Atualiza os dados de um produto existente | `200 OK` |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID | `204 No Content` |

---

## 🧪 Exemplos de Uso (`curl`)

### Cadastrar um produto (`POST`)
    curl -i -X POST http://localhost:8080/produtos -H "Content-Type: application/json" -d '{"nome":"Mouse Gamer","preco":149.90,"quantidade":15,"categoria":"Perifericos"}'

### Listar todos os produtos (`GET`)
    curl -i http://localhost:8080/produtos

### Atualizar um produto (`PUT`)
    curl -i -X PUT http://localhost:8080/produtos/1 -H "Content-Type: application/json" -d '{"nome":"Mouse Gamer Pro","preco":199.90,"quantidade":10,"categoria":"Perifericos"}'

### Deletar um produto (`DELETE`)
    curl -i -X DELETE http://localhost:8080/produtos/1

---

## ⚠️ Validações e Tratamento Global de Erros

A API utiliza `@Valid` em conjunto com `@RestControllerAdvice` (`GlobalExceptionHandler`) para retornar respostas padronizadas em JSON em caso de erro.

### Erro de validação (`400 Bad Request`)
Requisição:

    curl -i -X POST http://localhost:8080/produtos -H "Content-Type: application/json" -d '{"nome":"","preco":-10.00,"quantidade":-2,"categoria":""}'

Resposta:

    {"error":"Erro de validação","campos":{"preco":"O preço deve ser maior que zero.","categoria":"A categoria é obrigatória.","nome":"O nome do produto é obrigatório.","quantidade":"A quantidade não pode ser negativa."},"timestamp":"2026-12-30T01:12:08.243616746Z","status":400}

### Erro de regra de negócio (`400 Bad Request`)
Produto com nome já existente:

    {"error":"Já existe um produto com o nome: Mouse Gamer","timestamp":"2026-12-30T12:09:15.771954643Z","status":400}

### Erro de recurso não encontrado (`404 Not Found`)
ID inexistente:

    {"error":"Produto não encontrado com id: 999","timestamp":"2026-12-30T12:31:07.852662315Z","status":404}

---

## 👨‍💻 Autor

Desenvolvido por **Nicollas Godinho**  
GitHub: [@Nicollas-Godinho-Dev](https://github.com/Nicollas-Godinho-Dev)