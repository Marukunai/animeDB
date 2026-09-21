package grupo4.anime.repository;

import grupo4.anime.model.Anime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Acceso a datos de animes vía JdbcTemplate, llamando siempre a stored
 * procedures definidos en files/Procedures.sql (nunca SQL inline aquí).
 */
@Repository
public class AnimeRepository {
    private final JdbcTemplate jdbcTemplate;

    public AnimeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Anime> animeRowMapper = (rs, rowNum) -> new Anime(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getString("type"),
            rs.getInt("year"),
            rs.getString("image"),
            rs.getString("originalname"),
            rs.getString("rating"),
            rs.getString("demography"),
            rs.getString("genre"),
            rs.getString("image2"),
            rs.getString("image3"),
            rs.getBoolean("active")
    );

    /** CALL ObtenerAnimes() */
    public List<Anime> obtenerAnimes() {
        return jdbcTemplate.query("CALL ObtenerAnimes()", animeRowMapper);
    }

    /** CALL ObtenerAnimePorId(id) */
    public Optional<Anime> findById(int id) {
        List<Anime> animes = jdbcTemplate.query("CALL ObtenerAnimePorId(?)", animeRowMapper, id);
        return animes.stream().findFirst();
    }

    /** CALL InsertarAnime(...) */
    public int insertarAnimes(Anime anime) {
        return jdbcTemplate.update("CALL InsertarAnime(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive());
    }

    /** CALL ActualizarAnime(...) */
    public int actualizarAnimes(int id, Anime anime) {
        return jdbcTemplate.update("CALL ActualizarAnime(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                id, anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive());
    }

    /** CALL EliminarAnime(id) */
    public int eliminarAnimes(int id) {
        return jdbcTemplate.update("CALL EliminarAnime(?)", id);
    }
}
