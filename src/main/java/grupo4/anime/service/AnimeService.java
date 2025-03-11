package grupo4.anime.service;

import grupo4.anime.model.Anime;
import grupo4.anime.repository.AnimeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AnimeService {

    private final AnimeRepository animeRepository;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    public List<Anime> getAllAnimes() {
        return animeRepository.obtenerAnimes();
    }

    public Optional<Anime> getAnimeById(int id) {
        return animeRepository.findById(id);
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