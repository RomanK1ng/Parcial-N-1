public class Auto extends Vehiculo {
    private int cantidadPasajeros;

    public Auto(String patente, String marca, int capacidad, int cantidadPasajeros) {
        super(patente, marca, capacidad);
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public int getCantidadPasajeros() { return cantidadPasajeros; }

    @Override
    public String mostrarDatos() {
        return "Auto [" + getMarca() + "] - Pasajeros: " + cantidadPasajeros;
    }
}
