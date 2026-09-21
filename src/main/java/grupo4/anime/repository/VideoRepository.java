package grupo4.anime.repository;

import grupo4.anime.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Único repositorio del proyecto que usa Spring Data JPA en vez de stored
 * procedures. findByIdAnime la genera Spring a partir del nombre del método;
 * el resto de operaciones vienen de {@link VideoRepositoryCustom}.
 */
@Repository
public interface VideoRepository extends JpaRepository<Video, Long>, VideoRepositoryCustom {
    List<Video> findByIdAnime(int idAnime);
}
