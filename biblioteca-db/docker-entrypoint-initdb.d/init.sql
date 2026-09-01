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

INSERT INTO livros (titulo, autor, isbn, quantidade_disponivel) VALUES
('Clean Code', 'Robert C. Martin', '9780132350884', 3),
('Java Efetivo', 'Joshua Bloch', '9788576082675', 2),
('Spring Boot em Acao', 'Craig Walls', '9788575225363', 4);

INSERT INTO leitores (nome, email, telefone) VALUES
('Ana Souza', 'ana.souza@email.com', '11999990001'),
('Bruno Lima', 'bruno.lima@email.com', '11999990002'),
('Carla Mendes', 'carla.mendes@email.com', '11999990003');
