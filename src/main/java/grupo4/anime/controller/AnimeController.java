package grupo4.anime.controller;

import grupo4.anime.dto.AnimeDTO;
import grupo4.anime.model.Anime;
import grupo4.anime.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * CRUD de animes del catálogo, consumido por animeApp para listar y
 * mostrar el detalle de cada anime. Delega toda la lógica en {@link AnimeService}.
 */
@RestController
@RequestMapping("/animes")
public class AnimeController {
    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    /** Devuelve el catálogo completo de animes. */
    @GetMapping
    public ResponseEntity<List<AnimeDTO>> getAllAnimes() {
        return ResponseEntity.ok(animeService.getAllAnimes());
    }

    /** Devuelve un anime por id, o 404 si no existe. */
    @GetMapping("/{id}")
    public ResponseEntity<AnimeDTO> getAnimeById(@PathVariable int id) {
        Optional<AnimeDTO> anime = animeService.getAnimeById(id);
        return anime.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    /** Crea un nuevo anime en el catálogo. */
    @PostMapping
    public ResponseEntity<String> createAnime(@RequestBody Anime anime) {
        int rowsAffected = animeService.createAnime(anime);
        return rowsAffected > 0
                ? ResponseEntity.status(HttpStatus.CREATED).body("Anime creado correctamente.")
                : ResponseEntity.badRequest().body("Error al crear el anime.");
    }

    /** Actualiza los datos de un anime existente. */
    @PutMapping("/{id}")
    public ResponseEntity<String> updateAnime(@PathVariable int id, @RequestBody Anime anime) {
        int rowsAffected = animeService.updateAnime(id, anime);
        return rowsAffected > 0
                ? ResponseEntity.ok("Anime actualizado correctamente.")
                : ResponseEntity.notFound().build();
    }

    /** Elimina un anime del catálogo. */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnime(@PathVariable int id) {
        int rowsAffected = animeService.deleteAnime(id);
        return rowsAffected > 0
                ? ResponseEntity.ok("Anime eliminado correctamente.")
                : ResponseEntity.notFound().build();
    }
}
