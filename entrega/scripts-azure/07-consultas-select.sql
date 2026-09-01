USE biblioteca_db;

SELECT * FROM livros;
SELECT * FROM leitores;

SELECT id, titulo, autor, isbn, quantidade_disponivel FROM livros WHERE id = 1;
SELECT id, nome, email, telefone FROM leitores WHERE id = 1;
