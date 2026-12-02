USE biblioteca;

CREATE TABLE livros (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    codigo_isbn VARCHAR(255) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    ano_publicacao DATE NOT NULL
);
