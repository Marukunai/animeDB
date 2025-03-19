package grupo4.anime.dao;

import grupo4.anime.dto.UsuarioDTO;
import grupo4.anime.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioDAO {
    public UsuarioDTO toDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getName(),
                usuario.getEmail(),
                usuario.getPhone()
        );
    }
}