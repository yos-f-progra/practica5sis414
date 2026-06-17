package com.practica5.peliculaapi.controller;

import com.practica5.peliculaapi.model.Pelicula;
import com.practica5.peliculaapi.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService service;

    @GetMapping
    public List<Pelicula> listarTodas() {
        return service.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Pelicula obtenerUna(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    public Pelicula crear(@RequestBody Pelicula pelicula) {
        return service.guardar(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id, @RequestBody Pelicula peliculaActualizada) {
        Pelicula existente = service.obtenerPorId(id);
        if (existente != null) {
            existente.setTitulo(peliculaActualizada.getTitulo());
            existente.setDirector(peliculaActualizada.getDirector());
            existente.setAnioLanzamiento(peliculaActualizada.getAnioLanzamiento());
            existente.setGenero(peliculaActualizada.getGenero());
            existente.setSinopsis(peliculaActualizada.getSinopsis());
            return service.guardar(existente);
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}