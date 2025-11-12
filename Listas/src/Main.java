public class Main {
    public static void main(String[] args) {
        

     ListaDoble lista = new ListaDoble(10);

     lista.agregar(20);
     lista.agregar(1);
     lista.agregar(22);
     lista.agregar(8);
     lista.agregar(29);
     lista.agregar(32);
     lista.agregar(20);
     
     lista.MostrarAdelante();

     lista.MostrarAtras();

     lista.Eliminar(3);
     lista.MostrarAdelante();
     lista.MostrarAtras();



    }
}
