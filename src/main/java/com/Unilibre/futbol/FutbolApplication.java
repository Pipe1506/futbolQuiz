package com.Unilibre.futbol;

import com.Unilibre.futbol.Ventanas.RegistroVentana;
import com.Unilibre.futbol.Jugador.Equipo;
import com.Unilibre.futbol.Repositorios.EquipoRepo;
import com.Unilibre.futbol.Repositorios.JugadoresRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import java.awt.*;

@SpringBootApplication
public class FutbolApplication implements CommandLineRunner {

    @Autowired
    private EquipoRepo equipoRepo;

    @Autowired
    private JugadoresRepo jugadorRepo;

    public static void main(String[] args) {
        new SpringApplicationBuilder(FutbolApplication.class)
                .headless(false)
                .run(args);
    }

    @Override
    public void run(String... args) {
        if (equipoRepo.count() == 0) {
            Equipo e1 = new Equipo();
            e1.setNombre("nacional");
            Equipo e2 = new Equipo();
            e2.setNombre("Millonarios");
            Equipo e3 = new Equipo();
            e1.setNombre("Cucuta");
            Equipo e4 = new Equipo();
            e2.setNombre("Tolima");
            equipoRepo.save(e1);
            equipoRepo.save(e2);
            equipoRepo.save(e3);
            equipoRepo.save(e4);
        }

        EventQueue.invokeLater(() -> {
            new RegistroVentana(equipoRepo.findAll(), jugadorRepo);
        });

    }
}