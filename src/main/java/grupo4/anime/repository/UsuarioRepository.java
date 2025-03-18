package grupo4.anime.repository;

import grupo4.anime.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Usuario> usuarioRowMapper = (rs, rowNum) -> {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setName(rs.getString("name"));
        usuario.setEmail(rs.getString("email"));
        usuario.setPassword(rs.getString("password"));
        usuario.setPhone(rs.getString("phone"));
        return usuario;
    };

    public List<Usuario> findAll() {
        return jdbcTemplate.query("CALL ObtenerUsuarios()", usuarioRowMapper);
    }

    public Optional<Usuario> findById(int id) {
        List<Usuario> usuarios = jdbcTemplate.query("CALL ObtenerUsuarioPorId(?)", usuarioRowMapper, id);
        return usuarios.isEmpty() ? Optional.empty() : Optional.of(usuarios.get(0));
    }

    public Usuario save(Usuario usuario) {
        jdbcTemplate.update("CALL GuardarUsuario(?, ?, ?, ?, ?)",
                usuario.getId(), usuario.getName(), usuario.getEmail(), usuario.getPassword(), usuario.getPhone());
        return usuario;
    }

    public void deleteById(int id) {
        jdbcTemplate.update("CALL EliminarUsuario(?)", id);
    }

    public Optional<Usuario> findByEmailAndPassword(String email, String password) {
        List<Usuario> usuarios = jdbcTemplate.query("CALL ObtenerUsuarioPorEmailYPassword(?, ?)", usuarioRowMapper, email, password);
        return usuarios.isEmpty() ? Optional.empty() : Optional.of(usuarios.get(0));
    }

    public List<Usuario> searchByPattern(String text) {
        return jdbcTemplate.query("CALL BuscarUsuariosPorPatron(?)", usuarioRowMapper, text);
    }
}
