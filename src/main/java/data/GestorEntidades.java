package data;

import model.*;
import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            System.out.println(entidad.mostrarResumen());

            if (entidad instanceof RutaGastronomica) {
                System.out.println("Tipo detectado: Ruta Gastronomica");
            }

            if (entidad instanceof PaseoLacustre) {
                System.out.println("Tipo detectado: Paseo Lacustre");
            }

            if (entidad instanceof ExcursionCultural) {
                System.out.println("Tipo detectado: Excursion Cultural");
            }

            if (entidad instanceof Guia) {
                System.out.println("Tipo detectado: Guia");
            }

            if (entidad instanceof Vehiculo) {
                System.out.println("Tipo detectado: Vehiculo");
            }

            System.out.println("--------------------------------");
        }
    }
}