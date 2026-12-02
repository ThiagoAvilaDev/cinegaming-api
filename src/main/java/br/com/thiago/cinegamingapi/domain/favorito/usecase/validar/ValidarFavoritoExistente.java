package br.com.thiago.cinegamingapi.domain.favorito.usecase.validar;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;

public interface ValidarFavoritoExistente {

    CategoriaItem getCategoria();

    void validar(Long id);
}
