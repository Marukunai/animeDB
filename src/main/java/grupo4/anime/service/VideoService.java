package grupo4.anime.service;

import grupo4.anime.dao.VideoDAO;
import grupo4.anime.dto.VideoDTO;
import grupo4.anime.model.Video;
import grupo4.anime.repository.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Lógica de negocio de episodios/vídeos. A diferencia de Anime/Usuario/Favorito,
 * {@link VideoRepository} usa Spring Data JPA en vez de stored procedures.
 */
@Service
public class VideoService {

    private final VideoRepository videoRepository;
    private final VideoDAO videoDAO;

    public VideoService(VideoRepository videoRepository, VideoDAO videoDAO) {
        this.videoRepository = videoRepository;
        this.videoDAO = videoDAO;
    }

    public List<VideoDTO> getVideosPorAnime(int idAnime) {
        List<Video> videos = videoRepository.findByIdAnime(idAnime);
        return videos.stream().map(videoDAO::toDTO).collect(Collectors.toList());
    }

    public VideoDTO getVideoPorId(int id) {
        Video video = videoRepository.obtenerVideoPorId(id);
        return videoDAO.toDTO(video);
    }

    public int insertarVideo(Video video) {
        return videoRepository.insertarVideo(video);
    }

    public int actualizarVideo(int id, Video video) {
        return videoRepository.actualizarVideo(id, video);
    }

    public int eliminarVideo(int id) {
        return videoRepository.eliminarVideo(id);
    }
}
