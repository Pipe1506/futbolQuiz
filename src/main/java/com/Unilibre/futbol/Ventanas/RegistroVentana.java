package com.Unilibre.futbol.Ventanas;

import com.Unilibre.futbol.Jugador.Equipo;
import com.Unilibre.futbol.Jugador.Jugadores;
import com.Unilibre.futbol.Jugador.Posicion;
import com.Unilibre.futbol.Repositorios.JugadoresRepo;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RegistroVentana extends JFrame {
    private JTextField txtNombre = new JTextField();
    private JTextField txtIden = new JTextField();
    private JTextField txtNum = new JTextField();
    private JComboBox<Posicion> cbPos = new JComboBox<>(Posicion.values());
    private JComboBox<Equipo> cbEq;

    public RegistroVentana(List<Equipo> equipos, JugadoresRepo repo) {
        setTitle("Registro de Jugadores - Render");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));
        setLocationRelativeTo(null);

        cbEq = new JComboBox<>(equipos.toArray(new Equipo[0]));

        add(new JLabel(" Nombre:")); add(txtNombre);
        add(new JLabel(" Identificación:")); add(txtIden);
        add(new JLabel(" Número Preferido:")); add(txtNum);
        add(new JLabel(" Posición:")); add(cbPos);
        add(new JLabel(" Equipo:")); add(cbEq);

        JButton btnGuardar = new JButton("REGISTRAR");
        btnGuardar.setBackground(new Color(46, 204, 113));

        btnGuardar.addActionListener(e -> {
            try {
                Jugadores nuevo = new Jugadores();
                nuevo.setNombre(txtNombre.getText());
                nuevo.setIdentificacion(txtIden.getText());
                nuevo.setNumero(Integer.parseInt(txtNum.getText()));
                nuevo.setPosicion((Posicion) cbPos.getSelectedItem());
                nuevo.setEquipo((Equipo) cbEq.getSelectedItem());

                repo.save(nuevo);


                JOptionPane.showMessageDialog(this,
                        "Jugador " + nuevo.getNombre() + " del equipo " + nuevo.getEquipo().getNombre() + " se guardó");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        add(new JLabel(""));
        add(btnGuardar);
        setVisible(true);
    }
}
