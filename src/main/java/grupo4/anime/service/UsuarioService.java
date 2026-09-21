package grupo4.anime.service;

import grupo4.anime.dao.UsuarioDAO;
import grupo4.anime.dto.UsuarioDTO;
import grupo4.anime.model.Usuario;
import grupo4.anime.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Lógica de negocio de usuarios: CRUD, login y búsqueda. El acceso a datos
 * vive en {@link UsuarioRepository} (stored procedures); aquí solo se
 * orquesta y se mapea a {@link UsuarioDTO} para no exponer el password.
 */
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioDAO usuarioDAO;

    public UsuarioService(UsuarioRepository usuarioRepository, UsuarioDAO usuarioDAO) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioDAO = usuarioDAO;
    }

    public List<UsuarioDTO> getAllUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream().map(usuarioDAO::toDTO).collect(Collectors.toList());
    }

    public Optional<UsuarioDTO> getUsuarioById(int id) {
        return usuarioRepository.findById(id).map(usuarioDAO::toDTO);
    }

    public UsuarioDTO saveUsuario(Usuario usuario) {
        Usuario savedUsuario = usuarioRepository.save(usuario);
        return usuarioDAO.toDTO(savedUsuario);
    }

    public void deleteUsuario(int id) {
        usuarioRepository.deleteById(id);
    }

    /** Comparación de email+password en texto plano contra la BD (sin hash). */
    public Optional<UsuarioDTO> login(String email, String password) {
        return usuarioRepository.findByEmailAndPassword(email, password).map(usuarioDAO::toDTO);
    }

    public List<UsuarioDTO> searchUsuarios(String text) {
        List<Usuario> usuarios = usuarioRepository.searchByPattern(text);
        return usuarios.stream().map(usuarioDAO::toDTO).collect(Collectors.toList());
    }
}
