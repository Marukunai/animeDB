package grupo4.anime.service;

import com.example.favoritos.model.Favorito;
import com.example.favoritos.repository.FavoritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoritoService {

    @Autowired
    private FavoritoRepository favoritoRepository;

    public List<Favorito> obtenerTodos() {
        return favoritoRepository.findAll();
    }

    public Optional<Favorito> obtenerPorId(int iduser) {
        return favoritoRepository.findById(id);
    }

    public Favorito guardar(Favorito favorito) {
        return favoritoRepository.save(favorito);
    }

    public Favorito actualizar(Long id, Favorito nuevoFavorito) {
        return favoritoRepository.findById(id)
                .map(favorito -> {
                    favorito.setNombre(nuevoFavorito.getNombre());
                    favorito.setDescripcion(nuevoFavorito.getDescripcion());
                    favorito.setUrl(nuevoFavorito.getUrl());
                    return favoritoRepository.save(favorito);
                }).orElseThrow(() -> new RuntimeException("Favorito no encontrado"));
    }

    public void eliminar(Long id) {
        favoritoRepository.deleteById(id);
    }
}
