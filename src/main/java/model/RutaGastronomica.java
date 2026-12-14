package model;

public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(
            String nombre,
            int duracionHoras,
            int numeroDeParadas) {

        super(nombre, duracionHoras);

        this.numeroDeParadas = numeroDeParadas;
    }
    @Override
    public String mostrarResumen() {
        return "Ruta Gastronómica: " + nombre +
                " - Duración: " + duracionHoras + " horas";
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta Gastronomica: " + toString());
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                ", numeroDeParadas=" + numeroDeParadas +
                '}';
    }

}