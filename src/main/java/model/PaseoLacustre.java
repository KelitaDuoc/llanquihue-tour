package model;

public class PaseoLacustre extends ServicioTuristico {

    private String tipoEmbarcacion;

    public PaseoLacustre(
            String nombre,
            int duracionHoras,
            String tipoEmbarcacion) {

        super(nombre, duracionHoras);

        this.tipoEmbarcacion = tipoEmbarcacion;
    }
    @Override
    public String mostrarResumen() {
        return "Paseo Lacustre: " + nombre +
                " - Duración: " + duracionHoras + " horas";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo Lacustre: " + toString());
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                ", tipoEmbarcacion='" + tipoEmbarcacion + '\'' +
                '}';
    }
}