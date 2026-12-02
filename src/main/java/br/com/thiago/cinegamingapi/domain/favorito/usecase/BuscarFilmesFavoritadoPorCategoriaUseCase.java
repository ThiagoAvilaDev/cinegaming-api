package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito;
import br.com.thiago.cinegamingapi.domain.filme.CategoriaFilme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BuscarFilmesFavoritadoPorCategoriaUseCase {

    private final FavoritoRepository repository;

    public BuscarFilmesFavoritadoPorCategoriaUseCase(FavoritoRepository repository) {
        this.repository = repository;
    }


    public Page<DadosDetalhamentoPersonalizadoFavorito> buscarTodosPorCategoria(Long id, CategoriaFilme categoria, Pageable pageable) {
        return repository.encontrarTodosOsFilmesPorCategoria(id,categoria,pageable);
    }
}
