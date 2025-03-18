package grupo4.anime.controller;

import grupo4.anime.model.Favorito;
import grupo4.anime.service.FavoritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/favoritos")
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    @GetMapping
    public List<Favorito> obtenerTodos() {
        return favoritoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Favorito> obtenerPorId(@PathVariable int iduser) {
        Optional<Favorito> favorito = favoritoService.obtenerPorId(iduser);
        return favorito.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Favorito> crear(@RequestBody Favorito favorito) {
        Favorito nuevoFavorito = favoritoService.guardar(favorito);
        return ResponseEntity.status(201).body(nuevoFavorito);  // Retornar un 201 en lugar de 200 para la creación
    }

    @PutMapping("/{id}")
    public ResponseEntity<Favorito> actualizar(@PathVariable int iduser, @RequestBody Favorito nuevoFavorito) {
        Optional<Favorito> favoritoExistente = favoritoService.obtenerPorId(iduser);
        if (favoritoExistente.isPresent()) {
            nuevoFavorito.setId(iduser); // Asegurarse de que el ID se mantenga
            Favorito actualizado = favoritoService.actualizar(iduser, nuevoFavorito);
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Favorito> favoritoExistente = favoritoService.obtenerPorId(iduser);
        if (favoritoExistente.isPresent()) {
            favoritoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
