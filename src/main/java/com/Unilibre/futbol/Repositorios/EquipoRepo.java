package com.Unilibre.futbol.Repositorios;

import com.Unilibre.futbol.Jugador.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipoRepo extends JpaRepository<Equipo, Long> {
}
