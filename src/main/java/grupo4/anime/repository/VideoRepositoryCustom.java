package grupo4.anime.repository;

import grupo4.anime.model.Video;

public interface VideoRepositoryCustom {
    Video obtenerVideoPorId(int id);
    int insertarVideo(Video video);
    int actualizarVideo(int id, Video video);
    int eliminarVideo(int id);
}
