package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;

import java.util.ArrayList;

public class GestorServicios {

    public void crearServicios() {

        RutaGastronomica ruta1 =
                new RutaGastronomica("Ruta de Sabores", 4, 5);

        RutaGastronomica ruta2 =
                new RutaGastronomica("Mercados Locales", 3, 4);

        PaseoLacustre paseo1 =
                new PaseoLacustre("Lago Llanquihue", 2, "Catamaran");

        PaseoLacustre paseo2 =
                new PaseoLacustre("Bahia Frutillar", 1, "Lancha");

        ExcursionCultural excursion1 =
                new ExcursionCultural("Museo Colonial", 3, "Museo Aleman");

        ExcursionCultural excursion2 =
                new ExcursionCultural("Patrimonio Chilote", 5, "Iglesias de Chiloe");

        ArrayList<Registrable> servicios = new ArrayList<>();

        servicios.add(ruta1);
        servicios.add(ruta2);

        servicios.add(paseo1);
        servicios.add(paseo2);

        servicios.add(excursion1);
        servicios.add(excursion2);

        for (Registrable servicio : servicios) {

            System.out.println(servicio.mostrarResumen());

            if (servicio instanceof RutaGastronomica) {
                System.out.println("Tipo: Ruta Gastronómica");
            }

            if (servicio instanceof PaseoLacustre) {
                System.out.println("Tipo: Paseo Lacustre");
            }

            if (servicio instanceof ExcursionCultural) {
                System.out.println("Tipo: Excursión Cultural");
            }

            System.out.println("-------------------");
        }
    }
}