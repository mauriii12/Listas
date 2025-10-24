public class Camion extends Vehiculo {
    
    private double capacidadCarga;

   public double getCapacidadCarga(){
 
     return capacidadCarga;    
   }
    public void setCapacidadCarga(int capacidadCarga){

        this.capacidadCarga = capacidadCarga;
    }

    public Camion(String patente,String marca,int capacidad,double capacidadCarga){

        super(patente, marca, capacidad);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public String mostrarDatos(){
        return "Camion= " + getMarca() + ",Capacidad de carga= " + capacidadCarga;
    }
}
