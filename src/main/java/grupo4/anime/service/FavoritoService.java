package grupo4.anime.service;

import grupo4.anime.dao.FavoritoDAO;
import grupo4.anime.dto.FavoritoDTO;
import grupo4.anime.model.Favorito;
import grupo4.anime.repository.FavoritoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/** Lógica de negocio de la relación usuario-anime favorito. */
@Service
public class FavoritoService {
    private final FavoritoRepository favoritoRepository;
    private final FavoritoDAO favoritoDAO;

    public FavoritoService(FavoritoRepository favoritoRepository, FavoritoDAO favoritoDAO) {
        this.favoritoRepository = favoritoRepository;
        this.favoritoDAO = favoritoDAO;
    }

    public List<FavoritoDTO> getUserFavorites(int userId) {
        List<Favorito> favoritos = favoritoRepository.getUserFavorites(userId);
        return favoritos.stream().map(favoritoDAO::toDTO).collect(Collectors.toList());
    }

    public void addFavorite(int userId, int animeId) {
        favoritoRepository.addFavorite(userId, animeId);
    }

    public void removeFavorite(int userId, int animeId) {
        favoritoRepository.removeFavorite(userId, animeId);
    }
}
