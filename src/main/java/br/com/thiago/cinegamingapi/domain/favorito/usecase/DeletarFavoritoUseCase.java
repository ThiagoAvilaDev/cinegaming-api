package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.Favorito;
import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.infra.exceptions.RegrasDeNegocioException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class DeletarFavoritoUseCase {

    private final FavoritoRepository repository;

    public DeletarFavoritoUseCase(FavoritoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void buscarFavoritoERemover(Long idUsuario, Long idItem){

        Favorito favoritoEncontrado = repository.findById(idItem)
                .map(favorito -> {
                            if (!Objects.equals(favorito.getUsuarioId(),idUsuario)){
                                throw new RegrasDeNegocioException("Você não pode remover esse Favorito");
                            }
                            return favorito;

                }).orElseThrow(() -> new RegrasDeNegocioException("Favorito não encontrado"));

        repository.deleteById(favoritoEncontrado.getId());


    }
}
