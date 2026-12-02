package br.com.thiago.cinegamingapi.domain.favorito.usecase.validar;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;
import br.com.thiago.cinegamingapi.domain.filme.FilmeRepository;
import br.com.thiago.cinegamingapi.infra.exceptions.RegrasDeNegocioException;
import org.springframework.stereotype.Component;

@Component
public class ValidarFilmeFavoritoExistente implements ValidarFavoritoExistente {

    private final FilmeRepository repository;

    public ValidarFilmeFavoritoExistente(FilmeRepository repository) {
        this.repository = repository;
    }


    @Override
    public CategoriaItem getCategoria() {
        return CategoriaItem.FILME;
    }

    @Override
    public void validar(Long id) {
      if (!repository.existsByIdAndAtivoTrue(id)){
          throw new RegrasDeNegocioException("Filme não encontrado ou inativo!");
      }
    }
}
