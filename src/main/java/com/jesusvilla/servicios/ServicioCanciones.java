package com.jesusvilla.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jesusvilla.modelos.Cancion;
import com.jesusvilla.repositorios.RepositorioCanciones;

@Service
public class ServicioCanciones {

    private final RepositorioCanciones repoCanciones;

    public ServicioCanciones(RepositorioCanciones repoCanciones) {
        this.repoCanciones = repoCanciones;
    }

    public List<Cancion> obtenerTodasLasCanciones() {
        return (List<Cancion>) repoCanciones.findAll();
    }

    public Cancion obtenerCancionPorId(Long id) {
        return repoCanciones.findById(id).orElse(null);
    }

    public Cancion agregarCancion(Cancion cancion) {
        return repoCanciones.save(cancion);
    }

    public Cancion actualizaCancion(Cancion cancion) {
    return repoCanciones.save(cancion);
}
public void eliminaCancion(Long id) {
    repoCanciones.deleteById(id);
}


}