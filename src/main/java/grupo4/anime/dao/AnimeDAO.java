package grupo4.anime.dao;

import grupo4.anime.dto.AnimeDTO;
import grupo4.anime.model.Anime;
import org.springframework.stereotype.Component;

/** Convierte la entidad {@link grupo4.anime.model.Anime} a {@link grupo4.anime.dto.AnimeDTO}. */
@Component
public class AnimeDAO {
    public AnimeDTO toDTO(Anime anime) {
        return new AnimeDTO(
                anime.getId(),
                anime.getName(),
                anime.getDescription(),
                anime.getType(),
                anime.getYear(),
                anime.getImage(),
                anime.getOriginalName(),
                anime.getRating(),
                anime.getDemography(),
                anime.getGenre(),
                anime.getImage2(),
                anime.getImage3(),
                anime.isActive()
        );
    }
}