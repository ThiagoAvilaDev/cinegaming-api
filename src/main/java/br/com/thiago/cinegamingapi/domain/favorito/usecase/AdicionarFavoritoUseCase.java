package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.Favorito;
import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhesFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.usecase.validar.ValidarFavoritoExistente;
import br.com.thiago.cinegamingapi.infra.exceptions.RegrasDeNegocioException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdicionarFavoritoUseCase {

    private final FavoritoRepository repository;
    private final List<ValidarFavoritoExistente> validadores;



    public AdicionarFavoritoUseCase(FavoritoRepository repository, List<ValidarFavoritoExistente> validadores) {
        this.repository = repository;
        this.validadores = validadores;

    }

    @Transactional
    public DadosDetalhesFavorito favoritarNovoItem(Long idUsuario, DadosFavorito dadosItem) {
        validarVeracidadeDoItem(dadosItem);
        Favorito item = new Favorito(idUsuario,dadosItem.idItem(),dadosItem.categoriaItem());
       repository.save(item);
       return new DadosDetalhesFavorito(item);
    }

    private void validarVeracidadeDoItem(DadosFavorito dados){
        validadores.stream()
                .filter(validador -> validador.getCategoria().equals(dados.categoriaItem()))
                .findFirst()
                .orElseThrow(() -> new RegrasDeNegocioException("Categoria não suportada para validação!"))
                .validar(dados.idItem());


    }

}







