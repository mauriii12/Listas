

public class Main {
    public static void main(String[] args) {
        EmpresaTransporte empresa = new EmpresaTransporte("Transporte El Rápido", 10);

        
        Vehiculo v1 = new Auto("BZP201", "Mercedes", 2, 1);
        Vehiculo v2 = new Auto("SOE022","Fiat",4,2);
        Vehiculo v3 = new Camion("XY7902", "Ford", 4, 22.5);
        Vehiculo v4 = new Camion("XZW021", "Iveco", 10, 20.0);

        empresa.agregarVehiculo(v1);
        empresa.agregarVehiculo(v2);
        empresa.agregarVehiculo(v3);
        empresa.agregarVehiculo(v4);

        System.out.println("\n--- Flota Original ---");
        empresa.mostrarFlota();

        System.out.println("\n--- Flota Ordenada por Capacidad (mayor a menor) ---");
        empresa.ordenarPorCapacidad();
        empresa.mostrarFlota();

        System.out.println("\n--- Buscar Vehículos tipo 'Camion' ---");
        empresa.buscarPorTipo("Camion");

        System.out.println("\nCapacidad total de la empresa: " + empresa.calcularCapacidadTotal());
    }
}
