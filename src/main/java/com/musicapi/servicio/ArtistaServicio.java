package com.musicapi.servicio;

import com.musicapi.request.ArtistaRequest;
import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaServicio {

    private final ArtistaRepositorio artistaRepository;

    public ArtistaServicio(ArtistaRepositorio artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public Artista create(ArtistaRequest request) {
        Long newId = artistaRepository.generarId();
        Artista artista = new Artista(newId, request.getNombre(), request.getSolista(), request.getGeneroPrincipal());
        return artistaRepository.save(artista);
    }

    public List<Artista> findAll() {
        return artistaRepository.findAll();
    }

    public Optional<Artista> findById(Long artistaId) {
        return artistaRepository.findById(artistaId);
    }

    public boolean deleteById(Long artistaId) {
        return artistaRepository.deleteById(artistaId);
    }

    public Optional<Artista> update(Long artistaId, ArtistaRequest request) {
        Optional<Artista> existingOpt = artistaRepository.findById(artistaId);
        if (existingOpt.isEmpty()) {
            return Optional.empty();
        }

        Artista existing = existingOpt.get();
        existing.setNombre(request.getNombre());
        existing.setSolista(request.getSolista());
        existing.setGeneroPrincipal(request.getGeneroPrincipal());
        // ya esta en la lista, solo actualizamos los campos

        return Optional.of(existing);
    }
}
