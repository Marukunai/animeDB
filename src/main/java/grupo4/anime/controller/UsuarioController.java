package grupo4.anime.controller;

import grupo4.anime.dto.UsuarioDTO;
import grupo4.anime.model.Usuario;
import grupo4.anime.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * CRUD de usuarios más los endpoints de autenticación/búsqueda.
 *
 * OJO: el registro se hace con POST /usuarios (no existe /usuarios/register)
 * y el login vive en POST /usuarios/login. animeApp actualmente llama a
 * /register y /login (sin el prefijo /usuarios) — hay que alinear las rutas
 * de un lado o del otro para que el flujo funcione de punta a punta.
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /** Lista todos los usuarios registrados. */
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioService.getAllUsuarios());
    }

    /** Devuelve un usuario por id, o 404 si no existe. */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> getUsuarioById(@PathVariable int id) {
        Optional<UsuarioDTO> usuario = usuarioService.getUsuarioById(id);
        return usuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    /** Registro de un nuevo usuario. */
    @PostMapping
    public ResponseEntity<UsuarioDTO> createUsuario(@RequestBody Usuario usuario) {
        UsuarioDTO savedUsuario = usuarioService.saveUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUsuario);
    }

    /** Actualiza los datos de un usuario existente. */
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUsuario(@PathVariable int id, @RequestBody Usuario usuario) {
        if (usuarioService.getUsuarioById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        usuario.setId(id);
        usuarioService.saveUsuario(usuario);
        return ResponseEntity.ok("Usuario actualizado correctamente.");
    }

    /** Elimina un usuario. */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUsuario(@PathVariable int id) {
        if (usuarioService.getUsuarioById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        usuarioService.deleteUsuario(id);
        return ResponseEntity.ok("Usuario eliminado correctamente.");
    }

    /**
     * Login por email + password (comparación en texto plano, sin hash;
     * pendiente de mejora si esto llegase a producción).
     */
    @PostMapping("/login")
    public ResponseEntity<UsuarioDTO> login(@RequestParam String email, @RequestParam String password) {
        return usuarioService.login(email, password)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    /** Búsqueda de usuarios por coincidencia parcial de texto (nombre/email). */
    @GetMapping("/search")
    public ResponseEntity<List<UsuarioDTO>> searchUsuarios(@RequestParam String text) {
        return ResponseEntity.ok(usuarioService.searchUsuarios(text));
    }
}
