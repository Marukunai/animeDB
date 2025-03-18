package grupo4.anime.repository;

import grupo4.anime.model.Anime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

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

    public List<Anime> obtenerAnimes() {
        return jdbcTemplate.query("CALL ObtenerAnimes()", animeRowMapper);
    }

    public Optional<Anime> findById(int id) {
        List<Anime> animes = jdbcTemplate.query("CALL ObtenerAnimePorId(?)", animeRowMapper, id);
        return animes.stream().findFirst();
    }

    public int insertarAnimes(Anime anime) {
        return jdbcTemplate.update("CALL InsertarAnime(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive());
    }

    public int actualizarAnimes(int id, Anime anime) {
        return jdbcTemplate.update("CALL ActualizarAnime(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                id, anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive());
    }

    public int eliminarAnimes(int id) {
        return jdbcTemplate.update("CALL EliminarAnime(?)", id);
    }
}