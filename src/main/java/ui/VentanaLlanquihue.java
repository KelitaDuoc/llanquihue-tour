package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import model.Registrable;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import model.Guia;
import model.Vehiculo;

public class VentanaLlanquihue extends JFrame {

    private JComboBox<String> cmbTipo;
    private JTextField txtNombre;
    private JTextField txtDuracion;

    private JButton btnAgregar;

    private JTextArea areaSalida;

    private ArrayList<Registrable> entidades =
            new ArrayList<>();

    public VentanaLlanquihue() {

        setTitle("Llanquihue Tour");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cmbTipo = new JComboBox<>();

        cmbTipo.addItem("Ruta Gastronomica");
        cmbTipo.addItem("Paseo Lacustre");
        cmbTipo.addItem("Excursion Cultural");
        cmbTipo.addItem("Guia");
        cmbTipo.addItem("Vehiculo");

        txtNombre = new JTextField(15);
        txtDuracion = new JTextField(15);

        btnAgregar = new JButton("Agregar");

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);

        JPanel panel = new JPanel();

        panel.add(new JLabel("Tipo"));
        panel.add(cmbTipo);

        panel.add(new JLabel("Nombre"));
        panel.add(txtNombre);

        panel.add(new JLabel("Duración / Capacidad"));
        panel.add(txtDuracion);

        panel.add(btnAgregar);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(areaSalida), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {

            try {

                String tipo =
                        cmbTipo.getSelectedItem().toString();

                String nombre =
                        txtNombre.getText();

                String texto =
                        txtDuracion.getText();

                if (nombre.isEmpty() ||
                        texto.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Debe completar todos los campos"
                    );
                    return;
                }

                int valor =
                        Integer.parseInt(texto);

                Registrable entidad;

                if (tipo.equals("Ruta Gastronomica")) {

                    entidad =
                            new RutaGastronomica(
                                    nombre,
                                    valor,
                                    5
                            );

                } else if (tipo.equals("Paseo Lacustre")) {

                    entidad =
                            new PaseoLacustre(
                                    nombre,
                                    valor,
                                    "Lancha"
                            );

                } else if (tipo.equals("Excursion Cultural")) {

                    entidad =
                            new ExcursionCultural(
                                    nombre,
                                    valor,
                                    "Museo"
                            );

                } else if (tipo.equals("Guia")) {

                    entidad =
                            new Guia(
                                    nombre,
                                    "Turismo General"
                            );

                } else {

                    entidad =
                            new Vehiculo(
                                    nombre,
                                    valor
                            );
                }

                entidades.add(entidad);

                areaSalida.append(
                        entidad.mostrarResumen() + "\n"
                );

                if (entidad instanceof RutaGastronomica) {

                    areaSalida.append(
                            "Tipo detectado: Ruta Gastronomica\n"
                    );
                }

                if (entidad instanceof PaseoLacustre) {

                    areaSalida.append(
                            "Tipo detectado: Paseo Lacustre\n"
                    );
                }

                if (entidad instanceof ExcursionCultural) {

                    areaSalida.append(
                            "Tipo detectado: Excursion Cultural\n"
                    );
                }

                if (entidad instanceof Guia) {

                    areaSalida.append(
                            "Tipo detectado: Guia\n"
                    );
                }

                if (entidad instanceof Vehiculo) {

                    areaSalida.append(
                            "Tipo detectado: Vehiculo\n"
                    );
                }

                areaSalida.append(
                        "-------------------------\n"
                );

                txtNombre.setText("");
                txtDuracion.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar un número válido"
                );
            }
        });
    }
}