package grupo4.anime.controller;

import grupo4.anime.dto.VideoDTO;
import grupo4.anime.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Expone los episodios/vídeos asociados a un anime. */
@RestController
@RequestMapping("/videos")
@CrossOrigin(origins = "*")
public class VideoController {

    @Autowired
    private VideoService videoService;

    /** Lista los episodios de un anime concreto. */
    @GetMapping("/anime/{idAnime}")
    public List<VideoDTO> obtenerVideosPorAnime(@PathVariable int idAnime) {
        return videoService.getVideosPorAnime(idAnime);
    }
}
