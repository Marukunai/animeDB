package grupo4.anime.repository;

import grupo4.anime.model.Favorito;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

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

    public List<Favorito> getUserFavorites(int userId) {
        return jdbcTemplate.query("CALL GetUserFavorites(?)", favoritoRowMapper, userId);
    }

    public void addFavorite(int userId, int animeId) {
        jdbcTemplate.update("CALL AddFavorite(?, ?)", userId, animeId);
    }

    public void removeFavorite(int userId, int animeId) {
        jdbcTemplate.update("CALL RemoveFavorite(?, ?)", userId, animeId);
    }
}