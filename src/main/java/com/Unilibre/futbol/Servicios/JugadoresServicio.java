package com.Unilibre.futbol.Servicios;

import com.Unilibre.futbol.Jugador.Jugadores;
import com.Unilibre.futbol.Repositorios.JugadoresRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JugadoresServicio {

    @Autowired
    private JugadoresRepo jugadoresRepositorio;

    public Jugadores guardar(Jugadores jugador) {
        return jugadoresRepositorio.save(jugador);
    }
}
