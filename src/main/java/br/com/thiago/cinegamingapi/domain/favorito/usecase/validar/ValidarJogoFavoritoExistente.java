package br.com.thiago.cinegamingapi.domain.favorito.usecase.validar;

import br.com.thiago.cinegamingapi.domain.favorito.CategoriaItem;
import br.com.thiago.cinegamingapi.domain.jogo.JogoRepository;
import br.com.thiago.cinegamingapi.infra.exceptions.RegrasDeNegocioException;
import org.springframework.stereotype.Component;

@Component
public class ValidarJogoFavoritoExistente implements ValidarFavoritoExistente {

    private final JogoRepository jogoRepository;

    public ValidarJogoFavoritoExistente(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }


    @Override
    public CategoriaItem getCategoria() {
        return CategoriaItem.JOGO;
    }

    @Override
    public void validar(Long id) {
        if (!jogoRepository.existsByIdAndAtivoTrue(id)){
            throw new RegrasDeNegocioException("Jogo não encontrado ou inativo!");
        }

    }
}
