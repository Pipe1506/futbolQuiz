package com.Unilibre.futbol.Repositorios;

import com.Unilibre.futbol.Jugador.Jugadores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadoresRepo extends JpaRepository<Jugadores, Long> {
}
