package com.Unilibre.futbol.Jugador;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "jugador")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Jugadores {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    private String nombre;
    private String identificacion;
    private int numero;
    private Posicion posicion;

    @Enumerated(EnumType.STRING)


    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;
}

