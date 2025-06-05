package grupo4.anime.controller;

import grupo4.anime.dto.FavoritoDTO;
import grupo4.anime.service.FavoritoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favoritos")
public class FavoritoController {
    private final FavoritoService favoritoService;

    public FavoritoController(FavoritoService favoritoService) {
        this.favoritoService = favoritoService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<FavoritoDTO>> getUserFavorites(@PathVariable int userId) {
        return ResponseEntity.ok(favoritoService.getUserFavorites(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<String> addFavorite(@RequestParam int userId, @RequestParam int animeId) {
        favoritoService.addFavorite(userId, animeId);
        return ResponseEntity.status(HttpStatus.CREATED).body("Favorito agregado correctamente.");
    }

    @DeleteMapping("/remove/{userId}/{animeId}")
    public ResponseEntity<String> removeFavorite(@RequestParam int userId, @RequestParam int animeId) {
        favoritoService.removeFavorite(userId, animeId);
        return ResponseEntity.ok("Favorito eliminado correctamente.");
    }
}