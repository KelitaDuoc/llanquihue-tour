package model;

public class ExcursionCultural extends ServicioTuristico {

    private String lugarHistorico;

    public ExcursionCultural(
            String nombre,
            int duracionHoras,
            String lugarHistorico) {

        super(nombre, duracionHoras);

        this.lugarHistorico = lugarHistorico;
    }
    @Override
    public String mostrarResumen() {
        return "Excursión Cultural: " + nombre +
                " - Duración: " + duracionHoras + " horas";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursion Cultural: " + toString());
    }

    @Override
    public String toString() {
        return "ExcursionCultural{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                ", lugarHistorico='" + lugarHistorico + '\'' +
                '}';
    }
}