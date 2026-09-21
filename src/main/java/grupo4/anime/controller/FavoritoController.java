package grupo4.anime.controller;

import grupo4.anime.dto.FavoritoDTO;
import grupo4.anime.service.FavoritoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Gestiona la relación de favoritos entre un usuario y los animes.
 *
 * OJO: addFavorite/removeFavorite están anotados con @RequestParam aunque
 * removeFavorite declara variables de ruta ({userId}/{animeId}) — con la
 * firma actual, Spring espera userId/animeId como query params en ambos
 * casos, no como parte de la URL. El cliente Android (animeApp) no siempre
 * llama de esta forma; revisar antes de dar por hecho que un favorito se
 * ha guardado/borrado.
 */
@RestController
@RequestMapping("/favoritos")
public class FavoritoController {
    private final FavoritoService favoritoService;

    public FavoritoController(FavoritoService favoritoService) {
        this.favoritoService = favoritoService;
    }

    /** Lista los animes marcados como favoritos por un usuario. */
    @GetMapping("/{userId}")
    public ResponseEntity<List<FavoritoDTO>> getUserFavorites(@PathVariable int userId) {
        return ResponseEntity.ok(favoritoService.getUserFavorites(userId));
    }

    /** Añade un anime a favoritos. Espera userId/animeId como query params. */
    @PostMapping("/add")
    public ResponseEntity<String> addFavorite(@RequestParam int userId, @RequestParam int animeId) {
        favoritoService.addFavorite(userId, animeId);
        return ResponseEntity.status(HttpStatus.CREATED).body("Favorito agregado correctamente.");
    }

    /** Quita un anime de favoritos. Ver nota de la clase sobre @RequestParam vs @PathVariable. */
    @DeleteMapping("/remove/{userId}/{animeId}")
    public ResponseEntity<String> removeFavorite(@RequestParam int userId, @RequestParam int animeId) {
        favoritoService.removeFavorite(userId, animeId);
        return ResponseEntity.ok("Favorito eliminado correctamente.");
    }
}
