package grupo4.anime.controller;

import grupo4.anime.model.Anime;
import grupo4.anime.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/animes")
public class AnimeController {
    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public ResponseEntity<List<Anime>> getAllAnimes() {
        return ResponseEntity.ok(animeService.getAllAnimes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Anime> getAnimeById(@PathVariable int id) {
        Optional<Anime> anime = animeService.getAnimeById(id);
        return anime.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createAnime(@RequestBody Anime anime) {
        int rowsAffected = animeService.createAnime(anime);
        if (rowsAffected > 0) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Anime creado correctamente.");
        } else {
            return ResponseEntity.badRequest().body("Error al crear el anime.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateAnime(@PathVariable int id, @RequestBody Anime anime) {
        int rowsAffected = animeService.updateAnime(id, anime);
        if (rowsAffected > 0) {
            return ResponseEntity.ok("Anime actualizado correctamente.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnime(@PathVariable int id) {
        int rowsAffected = animeService.deleteAnime(id);
        if (rowsAffected > 0) {
            return ResponseEntity.ok("Anime eliminado correctamente.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}