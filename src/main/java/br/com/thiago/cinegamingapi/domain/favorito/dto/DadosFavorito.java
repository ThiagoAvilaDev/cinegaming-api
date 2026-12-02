package br.com.thiago.cinegamingapi.domain.favorito.dto;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;
import jakarta.validation.constraints.NotNull;

public record DadosFavorito(
        @NotNull(message = "Id é obrigatório") Long idItem,
        @NotNull(message = "Categoria é obrigatório") CategoriaItem categoriaItem) {


}
