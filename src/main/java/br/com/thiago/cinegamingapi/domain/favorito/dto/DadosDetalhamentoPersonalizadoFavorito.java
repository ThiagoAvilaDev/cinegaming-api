package br.com.thiago.cinegamingapi.domain.favorito.dto;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;

import java.time.LocalDateTime;

public record DadosDetalhamentoPersonalizadoFavorito(Long id,
                                                     Long idItem,
                                                     String nomeItem,
                                                     String descricao,
                                                     CategoriaItem categoriaItem,
                                                     LocalDateTime dataCriacao) {


}
