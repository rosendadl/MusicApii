package com.musicapi.repositorio;

import com.musicapi.model.Artista;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ArtistaRepositorio {

    // Requisito: almacenar en listas, iniciar vacias
    private final List<Artista> artistas = new ArrayList<>();
    private long nextId = 1L;

    public Long generarId() {
        return nextId++;
    }

    public Artista save(Artista artista) {
        artistas.add(artista);
        return artista;
    }

    public List<Artista> findAll() {
        return new ArrayList<>(artistas);
    }

    public Optional<Artista> findById(Long artistaId) {
        for (Artista a : artistas) {
            if (a.getArtistaId() != null && a.getArtistaId().equals(artistaId)) {
                return Optional.of(a);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(Long artistaId) {
        return artistas.removeIf(a -> a.getArtistaId() != null && a.getArtistaId().equals(artistaId));
    }
}
