create table foto_produto
(
    produto_id   bigint primary key not null,
    nome_arquivo varchar(150),
    descricao    varchar(150),
    content_type varchar(80),
    tamanho      int    not null,

    constraint fk_foto_produto_produto foreign key (produto_id) references produto (id)
)