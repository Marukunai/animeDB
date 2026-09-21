package grupo4.anime.repository;

import grupo4.anime.model.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Implementación de {@link VideoRepositoryCustom} con SQL directo (sin
 * stored procedures) usando NamedParameterJdbcTemplate.
 */
@Repository
public class VideoRepositoryImpl implements VideoRepositoryCustom {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    @Override
    public Video obtenerVideoPorId(int id) {
        String sql = "SELECT * FROM videos WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        return jdbcTemplate.queryForObject(sql, params, new BeanPropertyRowMapper<>(Video.class));
    }

    @Override
    public int insertarVideo(Video video) {
        String sql = "INSERT INTO videos (idanime, episode, url, image) " +
                "VALUES (:idAnime, :episode, :url, :image)";
        return jdbcTemplate.update(sql, new BeanPropertySqlParameterSource(video));
    }

    @Override
    public int actualizarVideo(int id, Video video) {
        String sql = "UPDATE videos SET idanime = :idAnime, episode = :episode, url = :url, image = :image " +
                "WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("idAnime", video.getIdAnime())
                .addValue("episode", video.getEpisode())
                .addValue("url", video.getUrl())
                .addValue("image", video.getImage());
        return jdbcTemplate.update(sql, params);
    }

    @Override
    public int eliminarVideo(int id) {
        String sql = "DELETE FROM videos WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        return jdbcTemplate.update(sql, params);
    }
}
