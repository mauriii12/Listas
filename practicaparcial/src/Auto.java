
 public class Auto extends Vehiculo {
 
       private int cantidadPasajeros;

 

     public int getCantidadPasajeros() {
          return cantidadPasajeros;
     }

     public void setCantidadPasajeros(int cantidadPasajeros) {
          this.cantidadPasajeros = cantidadPasajeros;
     }
      

     public Auto(String patente,String marca,int capacidad,int cantidadPasajeros) {

        super(patente, marca, capacidad);
          this.cantidadPasajeros = cantidadPasajeros;
     }
     @Override
     public String mostrarDatos() {

          return "Auto= " + getMarca() + ",pasajeros= " + cantidadPasajeros;

     }
}