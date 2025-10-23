public class Main {
    public static void main(String[] args) {
        EmpresaTransporte empresa = new EmpresaTransporte("Transporte Nacional");

        empresa.agregarVehiculo(new Auto("AA123BB", "Toyota", 5, 5));
        empresa.agregarVehiculo(new Camion("BB234CC", "Volvo", 15, 8.5));
        empresa.agregarVehiculo(new Auto("CC345DD", "Ford", 4, 4));
        empresa.agregarVehiculo(new Camion("DD456EE", "Mercedes", 20, 12.0));

        empresa.mostrarFlota();

        System.out.println("\nDemostración de Polimorfismo:");
        for (Vehiculo v : empresa.flota) {
            System.out.println(v.mostrarDatos());
        }

        empresa.ordenarPorCapacidad();
        System.out.println("\nFlota ordenada por capacidad (descendente):");
        empresa.mostrarFlota();

        empresa.buscarPorTipo("Auto");

        System.out.println("\nCapacidad total operativa: " + empresa.calcularCapacidadTotal());
    }
}
