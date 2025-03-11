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
        String sql = "SELECT * FROM animes";
        return jdbcTemplate.query(sql, animeRowMapper);
    }

    public Optional<Anime> findById(int id) {
        String sql = "SELECT * FROM animes WHERE id = ?";
        List<Anime> animes = jdbcTemplate.query(sql, animeRowMapper, id);
        return animes.stream().findFirst();
    }

    public int insertarAnimes(Anime anime) {
        String sql = "INSERT INTO animes (name, description, type, year, image, originalname, rating, demography, genre, image2, image3, active) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                                    anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                                    anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive());
    }

    public int actualizarAnimes(int id, Anime anime) {
        String sql = "UPDATE animes SET name = ?, description = ?, type = ?, year = ?, image = ?, originalname = ?, rating = ?, demography = ?, genre = ?, image2 = ?, image3 = ?, active = ? WHERE id = ?";
        return jdbcTemplate.update(sql, anime.getName(), anime.getDescription(), anime.getType(), anime.getYear(),
                                    anime.getImage(), anime.getOriginalName(), anime.getRating(), anime.getDemography(),
                                    anime.getGenre(), anime.getImage2(), anime.getImage3(), anime.isActive(), id);
    }

    public int eliminarAnimes(int id) {
        String sql = "DELETE FROM animes WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}