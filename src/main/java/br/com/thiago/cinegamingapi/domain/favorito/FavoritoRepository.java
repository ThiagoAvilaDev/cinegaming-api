package br.com.thiago.cinegamingapi.domain.favorito;

import br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito;
import br.com.thiago.cinegamingapi.domain.filme.CategoriaFilme;
import br.com.thiago.cinegamingapi.domain.jogo.CategoriaJogo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FavoritoRepository extends JpaRepository<Favorito, Long> {

    @Query(value = """ 
             SELECT new br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito(
                 f.id,f.idItem,fi.titulo,fi.descricao,f.categoriaItem,f.dataCriacao
             )
             FROM favorito f, filme fi
                 WHERE f.idItem = fi.id
                     AND f.categoriaItem = br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem.FILME
                         AND f.usuarioId = :idUsuario
    """)
    Page<DadosDetalhamentoPersonalizadoFavorito> encontrarTodosOsFilmesFavoritado(Long idUsuario, Pageable pageable);


    @Query(value = """
             SELECT new br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito(
                 f.id,f.idItem,j.titulo,j.descricao,f.categoriaItem,f.dataCriacao
             )
             FROM favorito f, jogo j
                 WHERE f.idItem = j.id
                     AND f.categoriaItem = br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem.JOGO
                         AND f.usuarioId = :idUsuario
    """)
    Page<DadosDetalhamentoPersonalizadoFavorito> encontrarTodosOsJogosFavoritado(Long idUsuario, Pageable pageable);



    @Query(value = """
                SELECT new br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito(
                 f.id,f.idItem,j.titulo,j.descricao,f.categoriaItem,f.dataCriacao
             )
                 FROM favorito f, jogo j
                     WHERE f.idItem = j.id
                         AND f.categoriaItem = br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem.JOGO
                             AND j.categoriaJogo = :categoriaItem
                                 AND f.usuarioId = :idUsuario
    """)
    Page<DadosDetalhamentoPersonalizadoFavorito> encontrarTodosOsJogosPorCategoria(Long idUsuario, CategoriaJogo  categoriaItem, Pageable pageable);



    @Query(value = """
            SELECT new br.com.thiago.cinegamingapi.domain.favorito.dto.DadosDetalhamentoPersonalizadoFavorito(
                 f.id,f.idItem,fi.titulo,fi.descricao,f.categoriaItem,f.dataCriacao
             )
              FROM favorito f, filme fi
                  WHERE f.idItem = fi.id
                      AND f.categoriaItem = br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem.FILME
                          AND fi.categoria = :categoria
                              AND f.usuarioId = :idUsuario
    """)
    Page<DadosDetalhamentoPersonalizadoFavorito> encontrarTodosOsFilmesPorCategoria(Long idUsuario, CategoriaFilme categoria, Pageable pageable);
}
