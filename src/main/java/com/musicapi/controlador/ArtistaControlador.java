package com.musicapi.controlador;

import com.musicapi.request.ArtistaRequest;
import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/artistas")
public class ArtistaControlador {

    private final ArtistaServicio artistaServicio;

    public ArtistaControlador(ArtistaServicio artistaServicio) {
        this.artistaServicio = artistaServicio;
    }

    // 1) Guardar artista
    @PostMapping
    public ResponseEntity<Artista> create(@RequestBody ArtistaRequest request) {
        Artista created = artistaServicio.create(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // 2) Ver todos
    @GetMapping
    public ResponseEntity<List<Artista>> findAll() {
        return ResponseEntity.ok(artistaServicio.findAll());
    }

    // 3) Ver uno
    @GetMapping("/{artistaId}")
    public ResponseEntity<Artista> findById(@PathVariable Long artistaId) {
        Optional<Artista> artistaOpt = artistaServicio.findById(artistaId);
        return artistaOpt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // 4) Borrar
    @DeleteMapping("/{artistaId}")
    public ResponseEntity<Void> delete(@PathVariable Long artistaId) {
        boolean deleted = artistaServicio.deleteById(artistaId);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }

    // 5) Actualizar
    @PutMapping("/{artistaId}")
    public ResponseEntity<Artista> update(@PathVariable Long artistaId, @RequestBody ArtistaRequest request) {
        Optional<Artista> updatedOpt = artistaServicio.update(artistaId, request);
        return updatedOpt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
