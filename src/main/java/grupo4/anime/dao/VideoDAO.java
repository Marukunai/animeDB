package grupo4.anime.dao;

import grupo4.anime.dto.VideoDTO;
import grupo4.anime.model.Video;
import org.springframework.stereotype.Component;

/** Convierte la entidad {@link grupo4.anime.model.Video} a {@link grupo4.anime.dto.VideoDTO}. */
@Component
public class VideoDAO {
    public VideoDTO toDTO(Video video) {
        return new VideoDTO(
                video.getId(),
                video.getIdAnime(),
                video.getEpisode(),
                video.getUrl(),
                video.getImage()
        );
    }
}