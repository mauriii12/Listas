public class ListaDoble {
    private int[] datos; // almacena los valores
    private int[] siguiente; // almacena el índice del siguiente nodo
    private int[] anterior; // almacena el índice del nodo anterior
    private int inicio; // índice del primer elemento
    private int fin; // índice del último elemento
    private int libre; // índice del próximo espacio libre
    private int capacidad; // tamaño máximo de la lista

    public ListaDoble(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        siguiente = new int[capacidad];
        anterior = new int[capacidad];
        inicio = -1;
        fin = -1;
        libre = 0;
    }

    public void agregar(int valor) {

        int nuevo = libre;

        if (libre >= capacidad) {
            System.out.println("Lista llena");
            return;
        }

        libre++;
        datos[nuevo] = valor;

        if (inicio == -1) {
            inicio = nuevo;
            fin = nuevo;
            anterior[nuevo] = -1;
            siguiente[nuevo] = -1;

        } else {

            anterior[nuevo] = fin;
            siguiente[nuevo] = -1;
            siguiente[fin] = nuevo;
            fin = nuevo;
        }

    }

    public void Eliminar(int posicion) {

        if (inicio == -1) {
            System.out.println("lista vacia");
            return;
        }

        int actual = inicio;
        int indice = 0;

        while (actual != -1 && indice < posicion) {
            actual = siguiente[actual]; // avanzo al siguiente nodo
            indice++;
        }

        if (actual == -1) {
            System.out.println("busqueda invalida");
            return;
        }

        if (actual == inicio) {
            inicio = siguiente[actual];
            if (inicio != -1) {
                anterior[inicio] = -1;
            }
        }
        if (actual == fin) {
            anterior[actual] = fin;
            siguiente[fin] = -1;

        }

        else {

            int ant = anterior[actual];
            int sig = siguiente[actual];
            siguiente[ant] = sig;
            anterior[sig] = ant;

        }

        System.out.println("Elemento " + posicion + " eliminado");

    }

    public void MostrarAdelante() {
        if (inicio == -1) {
            System.out.println("Lista vacia");
            return;
        }

        int actual = inicio;
        System.out.println("Lista hacia adelante:");
        while (actual != -1) {
            System.out.print(datos[actual] + " ");
            actual = siguiente[actual]; // pasa al siguiente índice
        }
        System.out.println();
    }

    public void MostrarAtras() {
        if (inicio == -1) {
            System.out.println("Lista vacia ");
            return;
        }
        int actual = fin;
 
          System.out.println("Lista hacia Atras");
        while (actual != -1) {
            System.out.println(datos[actual] + "");
            actual = anterior[actual];

        }
        System.out.println();

    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getLibre() {
        return libre;
    }

    public void setLibre(int libre) {
        this.libre = libre;
    }

    public int getFin() {
        return fin;
    }

    public void setFin(int fin) {
        this.fin = fin;
    }

    public int[] getAnterior() {
        return anterior;
    }

    public void setAnterior(int[] anterior) {
        this.anterior = anterior;
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {

        this.inicio = inicio;

    }

    public int[] getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(int[] siguiente) {
        this.siguiente = siguiente;
    }

    public int[] getDatos() {
        return datos;
    }

    public void setDatos(int[] datos) {
        this.datos = datos;
    }

}
