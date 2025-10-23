import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmpresaTransporte {
    private String nombre;
    public ArrayList<Vehiculo> flota;

    public EmpresaTransporte(String nombre) {
        this.nombre = nombre;
        this.flota = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v) {
        flota.add(v);
    }

    public void mostrarFlota() {
        System.out.println("\nFlota de " + nombre + ":");
        for (Vehiculo v : flota) {
            System.out.println(v.mostrarDatos());
        }
    }

    public int calcularCapacidadTotal() {
        int total = 0;
        for (Vehiculo v : flota) {
            total += v.getCapacidad();
        }
        return total;
    }

    public void ordenarPorCapacidad() {
        Collections.sort(flota, Comparator.comparing(Vehiculo::getCapacidad).reversed());
    }

    public void buscarPorTipo(String tipo) {
        System.out.println("\nVehículos tipo " + tipo + ":");
        for (Vehiculo v : flota) {
            if (v.getClass().getSimpleName().equalsIgnoreCase(tipo)) {
                System.out.println(v.mostrarDatos());
            }
        }
    }
}
