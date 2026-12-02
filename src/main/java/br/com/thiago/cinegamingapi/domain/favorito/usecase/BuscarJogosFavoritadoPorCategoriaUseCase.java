package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito;
import br.com.thiago.cinegamingapi.domain.jogo.CategoriaJogo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BuscarJogosFavoritadoPorCategoriaUseCase {
    private final FavoritoRepository repository;

    public BuscarJogosFavoritadoPorCategoriaUseCase(FavoritoRepository repository) {
        this.repository = repository;
    }

    public Page<DadosDetalhamentoPersonalizadoFavorito> buscarTodosPorCategoria(Long idUsuario, CategoriaJogo  categoriaItem, Pageable pageable) {

        return repository.encontrarTodosOsJogosPorCategoria(idUsuario,categoriaItem, pageable);
    }




}
