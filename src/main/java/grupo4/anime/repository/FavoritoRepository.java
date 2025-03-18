package grupo4.anime.repository;

import grupo4.anime.model.Favorito;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Optional;

public class FavoritoRepository {
    private final JdbcTemplate jdbcTemplate;

    public FavoritoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Favorito> obtenerFavoritos() {
        String sql = "SELECT * FROM favorite";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Favorito(new Favorito(rs.getInt("iduser"), rs.getInt("idanime"))));
    }

    public Optional<Favorito> findById(int iduser, int idanime) {
        String sql = "SELECT * FROM favorite WHERE iduser = ? AND idanime = ?";
        List<Favorito> favoritos = jdbcTemplate.query(sql, (rs, rowNum) ->
                new Favorite(new FavoriteId(rs.getInt("iduser"), rs.getInt("idanime"))), iduser, idanime);
        return favoritos.stream().findFirst();
    }

    public int insertarFavorito(Favorite favorite) {
        String sql = "INSERT INTO favorite (iduser, idanime) VALUES (?, ?)";
        return jdbcTemplate.update(sql, favorite.getId().getUserId(), favorite.getId().getAnimeId());
    }

    public int eliminarFavorito(int iduser, int idanime) {
        String sql = "DELETE FROM favorite WHERE iduser = ? AND idanime = ?";
        return jdbcTemplate.update(sql, iduser, idanime);
    }
}
