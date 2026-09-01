CREATE DATABASE IF NOT EXISTS biblioteca_db;
USE biblioteca_db;

CREATE TABLE IF NOT EXISTS livros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    autor VARCHAR(90) NOT NULL,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    quantidade_disponivel INT NOT NULL CHECK (quantidade_disponivel >= 0)
);

CREATE TABLE IF NOT EXISTS leitores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL
);
