package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BuscaJogosFavoritoUseCase {
    private final FavoritoRepository repository;

    public BuscaJogosFavoritoUseCase(FavoritoRepository repository) {
        this.repository = repository;
    }

    public Page<DadosDetalhamentoPersonalizadoFavorito> buscarTodos(Long idUsuario, Pageable pageable) {
        return repository.encontrarTodosOsJogosFavoritado(idUsuario,pageable);
    }
}
