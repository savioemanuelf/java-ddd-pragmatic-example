CREATE TABLE produto (
    id UUID NOT NULL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(300),
    preco DECIMAL(18, 2) NOT NULL
);