CREATE TABLE produto(
    id varchar(100) not null primary key,
    nome varchar(100) not null,
    descricao varchar(300),
    precoUnitario numeric(18, 2),
    quantidadeEstoque INTEGER not null
);