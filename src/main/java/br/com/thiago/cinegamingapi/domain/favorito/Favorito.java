package br.com.thiago.cinegamingapi.domain.favorito;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "favoritos")
@Entity(name = "favorito")
public class Favorito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private Long idItem;
    @Enumerated(EnumType.STRING)
    private CategoriaItem categoriaItem;
    private LocalDateTime dataCriacao;

    public Favorito(){
    }
    public Favorito(Long idUsuario, Long idItem, CategoriaItem categoria){
        this.usuarioId = idUsuario;
        this.idItem = idItem;
        this.categoriaItem = categoria;
        this.dataCriacao= LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getIdItem() {
        return idItem;
    }

    public CategoriaItem getCategoriaItem() {
        return categoriaItem;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
}
