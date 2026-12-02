package br.com.thiago.cinegamingapi.domain.favorito.controller;

import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhesFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito;
import br.com.thiago.cinegamingapi.domain.favorito.usecase.*;
import br.com.thiago.cinegamingapi.domain.filme.CategoriaFilme;
import br.com.thiago.cinegamingapi.domain.jogo.CategoriaJogo;
import br.com.thiago.cinegamingapi.domain.usuario.Usuario;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Favoritos", description = "Rota da funcionalidade Favorito para adicionar ou consultar novos itens.")
@RestController
@RequestMapping("/v1/favorito")
public class FavoritoController {
    private final AdicionarFavoritoUseCase favoritoUseCase;
    private final BuscaFilmesFavoritoUseCase buscarFilmes;
    private final BuscaJogosFavoritoUseCase buscarJogos;
    private final BuscarJogosFavoritadoPorCategoriaUseCase buscarJogosPorCategoria;
    private final BuscarFilmesFavoritadoPorCategoriaUseCase buscarFilmesPorCategoria;
    private final DeletarFavoritoUseCase deletarFavorito;

    public FavoritoController(AdicionarFavoritoUseCase favoritoAdicionarUseCase, BuscaFilmesFavoritoUseCase buscarFilmesFavoritado, BuscaJogosFavoritoUseCase buscarJogosFavoritado, BuscarJogosFavoritadoPorCategoriaUseCase buscarJogosPorCategoria, BuscarFilmesFavoritadoPorCategoriaUseCase buscarFilmesPorCategoria, DeletarFavoritoUseCase deletarFavorito) {
        this.favoritoUseCase = favoritoAdicionarUseCase;
        this.buscarFilmes = buscarFilmesFavoritado;
        this.buscarJogos = buscarJogosFavoritado;
        this.buscarJogosPorCategoria = buscarJogosPorCategoria;
        this.buscarFilmesPorCategoria = buscarFilmesPorCategoria;
        this.deletarFavorito = deletarFavorito;
    }

    @PostMapping
    public ResponseEntity<DadosDetalhesFavorito> adicionarNovoFavorito(@AuthenticationPrincipal Usuario logado, @RequestBody @Valid DadosFavorito dadosItem){
       var favoritoCriado = favoritoUseCase.favoritarNovoItem(logado.getId(),dadosItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(favoritoCriado);
    }


    @GetMapping("/filmes")
    public ResponseEntity<Page<DadosDetalhamentoPersonalizadoFavorito>> buscarTodosFilmesFavoritado(@AuthenticationPrincipal Usuario logado, Pageable pageable){
        return ResponseEntity.ok(buscarFilmes.buscarTodos(logado.getId(),pageable));

    }
    @GetMapping("/jogos")
    private ResponseEntity<Page<DadosDetalhamentoPersonalizadoFavorito>> buscarTodosJogosFavoritado(@AuthenticationPrincipal Usuario logado, Pageable pageable){
        return ResponseEntity.ok(buscarJogos.buscarTodos(logado.getId(),pageable));
    }

    @GetMapping("/jogos/categoria/{categoria}")
    public ResponseEntity<Page<DadosDetalhamentoPersonalizadoFavorito>> buscarJogoPorCategoria(@AuthenticationPrincipal Usuario logado, @PathVariable CategoriaJogo  categoria, Pageable pageable ){
        return ResponseEntity.ok(buscarJogosPorCategoria.buscarTodosPorCategoria(logado.getId(),categoria, pageable));
    }

    @GetMapping("/filmes/categoria/{categoria}")
    public ResponseEntity<Page<DadosDetalhamentoPersonalizadoFavorito>> buscarFilmePorCategoria(@AuthenticationPrincipal Usuario logado, @PathVariable CategoriaFilme categoria, Pageable pageable){
        return ResponseEntity.ok(buscarFilmesPorCategoria.buscarTodosPorCategoria(logado.getId(), categoria,pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerFavorito(@AuthenticationPrincipal Usuario logado, @PathVariable Long id){
        deletarFavorito.buscarFavoritoERemover(logado.getId(), id);
        return ResponseEntity.noContent().build();
    }



}
