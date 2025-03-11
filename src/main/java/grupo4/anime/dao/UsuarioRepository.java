package grupo4.anime.dao;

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

    private RowMapper<Usuario> usuarioRowMapper = (rs, rowNum) -> {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setName(rs.getString("name"));
        usuario.setEmail(rs.getString("email"));
        usuario.setPassword(rs.getString("password"));
        usuario.setPhone(rs.getString("phone"));
        return usuario;
    };

    public List<Usuario> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, usuarioRowMapper);
    }

    public Optional<Usuario> findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        List<Usuario> usuarios = jdbcTemplate.query(sql, new Object[]{id}, usuarioRowMapper);
        return usuarios.isEmpty() ? Optional.empty() : Optional.of(usuarios.get(0));
    }

    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            String sql = "INSERT INTO users (name, email, password, phone) VALUES (?, ?, ?, ?)";
            jdbcTemplate.update(sql, usuario.getName(), usuario.getEmail(), usuario.getPassword(), usuario.getPhone());
            return usuario;
        } else {
            String sql = "UPDATE users SET name = ?, email = ?, password = ?, phone = ? WHERE id = ?";
            jdbcTemplate.update(sql, usuario.getName(), usuario.getEmail(), usuario.getPassword(), usuario.getPhone(), usuario.getId());
            return usuario;
        }
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public Optional<Usuario> findByEmailAndPassword(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
        List<Usuario> usuarios = jdbcTemplate.query(sql, new Object[]{email, password}, usuarioRowMapper);
        return usuarios.isEmpty() ? Optional.empty() : Optional.of(usuarios.get(0));
    }

    public List<Usuario> searchByPattern(String text) {
        String sql = "SELECT * FROM users WHERE name LIKE ? OR email LIKE ?";
        return jdbcTemplate.query(sql, new Object[]{"%" + text + "%", "%" + text + "%"}, usuarioRowMapper);
    }
}
