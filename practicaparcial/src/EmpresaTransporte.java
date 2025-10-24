public class EmpresaTransporte {
    
    private String nombre;
    private Vehiculo[] flota;
    private int cantidad;


    public EmpresaTransporte(String nombre, int tamanioFlota) {
        this.nombre = nombre;
        this.flota = new Vehiculo[tamanioFlota];
        this.cantidad = 0;
    }


    public void agregarVehiculo(Vehiculo v) {
        if (cantidad < flota.length) {
            flota[cantidad] = v;
            cantidad++;
        } else {
            System.out.println("No hay más espacio en la flota.");
        }
    }

    // Mostrar todos los vehículos
    public void mostrarFlota() {
        System.out.println("Flota de " + nombre + ":");
        for (int i = 0; i < cantidad; i++) {
            System.out.println(" - " + flota[i].mostrarDatos());
        }
    }

    // Calcular capacidad total
    public int calcularCapacidadTotal() {
        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            total += flota[i].getCapacidad();
        }
        return total;
    }

    // Ordenar por capacidad (mayor a menor)
    public void ordenarPorCapacidad() {
        for (int i = 0; i < cantidad - 1; i++) {
            int indiceMax = i;
            for (int j = i + 1; j < cantidad; j++) {
                if (flota[j].getCapacidad() > flota[indiceMax].getCapacidad()) {
                    indiceMax = j;
                }
            }
            // Intercambio
            Vehiculo temp = flota[i];
            flota[i] = flota[indiceMax];
            flota[indiceMax] = temp;
        }
    }

    // Buscar por tipo (Auto o Camion)
    public void buscarPorTipo(String tipo) {
        System.out.println("Vehículos del tipo: " + tipo);
        for (int i = 0; i < cantidad; i++) {
            if (flota[i].getClass().getSimpleName().equalsIgnoreCase(tipo)) {
                System.out.println(" - " + flota[i].mostrarDatos());
            }
        }
    }


     

}
