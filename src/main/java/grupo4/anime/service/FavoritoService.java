package grupo4.anime.service;

import grupo4.anime.model.Favorito;
import grupo4.anime.repository.FavoritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoritoService {
    @Autowired
    private FavoritoRepository favoritoRepository;

    // Obtener todos los favoritos
    public List<Favorito> obtenerTodos() {
        return favoritoRepository.findById(idanime);
    }

    // Obtener favorito por ID
    public Optional<Favorito> obtenerPorId(int iduser) {
        return favoritoRepository.findById(iduser);
    }

    // Guardar un nuevo favorito
    public Favorito guardar(Favorito favorito) {
        return favoritoRepository.save(favorito);
    }

    // Actualizar un favorito existente
    public Favorito actualizar(int iduser, Favorito nuevoFavorito) {
        return favoritoRepository.findById(iduser, nuevoFavorito)
                .map(favorito -> {
                    favorito.setNombre(nuevoFavorito.getNombre());
                    favorito.setDescripcion(nuevoFavorito.getDescripcion());
                    favorito.setUrl(nuevoFavorito.getUrl());
                    return favoritoRepository.save(favorito);
                }).orElseThrow(() -> new RuntimeException("Favorito no encontrado"));
    }

    // Eliminar un favorito por ID
    public void eliminarFavorito(int idanime) {
        favoritoRepository.deleteById(idanime);
    }
}
