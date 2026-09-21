package grupo4.anime.repository;

import grupo4.anime.model.Favorito;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Acceso a datos de favoritos vía JdbcTemplate, siempre con stored procedures. */
@Repository
public class FavoritoRepository {
    private final JdbcTemplate jdbcTemplate;

    public FavoritoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Favorito> favoritoRowMapper = (rs, rowNum) -> new Favorito(
            rs.getInt("id"),
            rs.getInt("user_id"),
            rs.getInt("anime_id")
    );

    /** CALL GetUserFavorites(userId) */
    public List<Favorito> getUserFavorites(int userId) {
        return jdbcTemplate.query("CALL GetUserFavorites(?)", favoritoRowMapper, userId);
    }

    /** CALL AddFavorite(userId, animeId) */
    public void addFavorite(int userId, int animeId) {
        jdbcTemplate.update("CALL AddFavorite(?, ?)", userId, animeId);
    }

    /** CALL RemoveFavorite(userId, animeId) */
    public void removeFavorite(int userId, int animeId) {
        jdbcTemplate.update("CALL RemoveFavorite(?, ?)", userId, animeId);
    }
}
