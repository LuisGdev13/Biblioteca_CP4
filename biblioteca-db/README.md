# Biblioteca DB

Banco de dados MySQL para a Biblioteca API.

Este repositorio contem somente o banco de dados. Ele foi separado da API para permitir dois clones diferentes em uma prova de DevOps.

## Tecnologias

- MySQL 8.0
- Docker

## Estrutura

```text
biblioteca-db
├── docker-entrypoint-initdb.d
│   └── init.sql
└── Dockerfile.mysql
```

## Como criar a imagem

```bash
docker build -f Dockerfile.mysql -t biblioteca-mysql .
```

## Como rodar o banco

```bash
docker run --name biblioteca-mysql \
  -e MYSQL_ROOT_PASSWORD=troque-esta-senha-root \
  -e MYSQL_DATABASE=biblioteca_db \
  -e MYSQL_USER=biblioteca_user \
  -e MYSQL_PASSWORD=troque-esta-senha-user \
  -p 3306:3306 \
  biblioteca-mysql
```

## Dados de conexao para a API

```text
host: localhost
porta: 3306
database: biblioteca_db
usuario: biblioteca_user
senha: definida na variavel MYSQL_PASSWORD
```

## Tabelas

- livros
- leitores

O script inicial cria as tabelas e insere alguns dados de exemplo.
