CREATE  TABLE favoritos(
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    id_item BIGINT NOT NULL,
    categoria_item VARCHAR(100) NOT NULL,
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    primary key (id),
    CONSTRAINT uk_usuario_item_categoria UNIQUE (usuario_id,id_item,categoria_item)
);