package grupo4.anime.repository;

import grupo4.anime.model.Video;

/**
 * Operaciones sobre Video que no cubre {@link VideoRepository} vía JPA
 * y que se implementan a mano en {@link VideoRepositoryImpl} con SQL directo.
 */
public interface VideoRepositoryCustom {
    Video obtenerVideoPorId(int id);
    int insertarVideo(Video video);
    int actualizarVideo(int id, Video video);
    int eliminarVideo(int id);
}
