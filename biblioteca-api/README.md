# Biblioteca API

API REST em Java com Spring Boot para controle de livros e leitores.

Este repositorio contem somente o codigo da aplicacao Java. O banco de dados fica em outro repositorio/projeto.

## Tecnologias

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## Banco de dados esperado

A API espera um banco MySQL com estes dados de conexao:

```text
host: localhost
porta: 3306
database: biblioteca_db
usuario: biblioteca_user
senha: biblioteca_pass
```

Essas configuracoes podem ser alteradas por variaveis de ambiente:

```text
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
SERVER_PORT
```

## Como rodar a API

Com o banco MySQL ja rodando:

```bash
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/biblioteca_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
export SPRING_DATASOURCE_USERNAME="biblioteca_user"
export SPRING_DATASOURCE_PASSWORD="sua-senha-do-banco"
mvn spring-boot:run
```

Tambem da para gerar o arquivo `.jar`:

```bash
mvn clean package
java -jar target/biblioteca-api-1.0.0.jar
```

## Como criar a imagem Docker da API

```bash
docker build -t biblioteca-api .
```

O Dockerfile cria um usuario sem privilegio administrativo para rodar a aplicacao.

## Endpoints

```http
GET /health

GET /api/livros
GET /api/livros/{id}
POST /api/livros
PUT /api/livros/{id}
DELETE /api/livros/{id}

GET /api/leitores
GET /api/leitores/{id}
POST /api/leitores
PUT /api/leitores/{id}
DELETE /api/leitores/{id}
```

## Exemplo para cadastrar livro

```json
{
  "titulo": "Domain-Driven Design",
  "autor": "Eric Evans",
  "isbn": "9780321125217",
  "quantidadeDisponivel": 5
}
```

## Exemplo para cadastrar leitor

```json
{
  "nome": "Marina Costa",
  "email": "marina.costa@email.com",
  "telefone": "11988887777"
}
```

## Estrutura do projeto

```text
biblioteca-api
├── src/main/java/com/exemplo/biblioteca
│   ├── controller
│   ├── dto
│   ├── model
│   ├── repository
│   └── service
├── src/main/resources/application.properties
├── Dockerfile
└── pom.xml
```
