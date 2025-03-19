package grupo4.anime.dao;

import grupo4.anime.dto.FavoritoDTO;
import grupo4.anime.model.Favorito;
import org.springframework.stereotype.Component;

@Component
public class FavoritoDAO {
    public FavoritoDTO toDTO(Favorito favorito) {
        return new FavoritoDTO(
                favorito.getId(),
                favorito.getUserId(),
                favorito.getAnimeId()
        );
    }
}