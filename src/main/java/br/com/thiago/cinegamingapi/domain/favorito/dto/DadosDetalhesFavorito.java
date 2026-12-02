package br.com.thiago.cinegamingapi.domain.favorito.dto;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;
import br.com.thiago.cinegamingapi.domain.favorito.Favorito;

import java.time.LocalDateTime;

public record DadosDetalhesFavorito(Long id,
                                    Long idItem,
                                    CategoriaItem categoriaItem,
                                    LocalDateTime dataCriacao) {
    public DadosDetalhesFavorito(Favorito favorito){
        this(favorito.getId(),favorito.getIdItem(),favorito.getCategoriaItem(),favorito.getDataCriacao());
    }

}
