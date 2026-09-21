package grupo4.anime.service;

import grupo4.anime.dao.AnimeDAO;
import grupo4.anime.dto.AnimeDTO;
import grupo4.anime.model.Anime;
import grupo4.anime.repository.AnimeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Lógica de negocio del catálogo de animes: delega el acceso a datos en
 * {@link AnimeRepository} (stored procedures) y convierte a DTO con
 * {@link AnimeDAO} antes de devolver nada al controller.
 */
@Service
public class AnimeService {
    private final AnimeRepository animeRepository;
    private final AnimeDAO animeDAO;

    public AnimeService(AnimeRepository animeRepository, AnimeDAO animeDAO) {
        this.animeRepository = animeRepository;
        this.animeDAO = animeDAO;
    }

    public List<AnimeDTO> getAllAnimes() {
        List<Anime> animes = animeRepository.obtenerAnimes();
        return animes.stream().map(animeDAO::toDTO).collect(Collectors.toList());
    }

    public Optional<AnimeDTO> getAnimeById(int id) {
        return animeRepository.findById(id).map(animeDAO::toDTO);
    }

    public int createAnime(Anime anime) {
        return animeRepository.insertarAnimes(anime);
    }

    public int updateAnime(int id, Anime anime) {
        return animeRepository.actualizarAnimes(id, anime);
    }

    public int deleteAnime(int id) {
        return animeRepository.eliminarAnimes(id);
    }
}
