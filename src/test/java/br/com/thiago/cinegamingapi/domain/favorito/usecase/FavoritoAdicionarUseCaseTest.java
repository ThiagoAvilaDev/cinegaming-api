package br.com.thiago.cinegamingapi.domain.favorito.usecase;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;
import br.com.thiago.cinegamingapi.domain.favorito.Favorito;
import br.com.thiago.cinegamingapi.domain.favorito.FavoritoRepository;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.usecase.validar.ValidarFavoritoExistente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class FavoritoAdicionarUseCaseTest {

    @Mock
    FavoritoRepository repository;
    @Mock
    ValidarFavoritoExistente validador;

    AdicionarFavoritoUseCase favoritoAdicionar;

    @BeforeEach
    void setTest(){
      favoritoAdicionar = new AdicionarFavoritoUseCase(repository,List.of(validador));
    }


    @Test
    @DisplayName(value = "Testando a Rota Post para o cadastro com sucesso de um novo favorito")
    void cenario1(){
       Long usuarioId = 1L;
       var dto = new DadosFavorito(1L,CategoriaItem.JOGO);
       var novoFavorito = new Favorito(usuarioId,dto.idItem(),dto.categoriaItem());

        Mockito.when(validador.getCategoria()).thenReturn(dto.categoriaItem());
        Mockito.when(repository.save(Mockito.any(Favorito.class))).thenReturn(novoFavorito);

        var resultado = favoritoAdicionar.favoritarNovoItem(usuarioId,dto);

        Mockito.verify(validador).validar(dto.idItem());
        Mockito.verify(repository).save(Mockito.any(Favorito.class));
        assertNotNull(resultado);
        assertEquals(dto.idItem(),resultado.idItem());
        assertEquals(dto.categoriaItem(),resultado.categoriaItem());
        assertNotNull(resultado.dataCriacao());
        Mockito.verify(repository).save(Mockito.any(Favorito.class));


    }
}