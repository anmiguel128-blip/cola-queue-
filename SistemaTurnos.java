import java.util.Stack;

/*====================================================
            COLA DINÁMICA BASE
====================================================*/
class SistemaTurnos {

    // Nodo
    private static class Nodo {
        String cliente;
        Nodo siguiente;

        Nodo(String c) {
            cliente = c;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int tamanio;

    // E4.0 ENQUEUE
    public void enqueue(String cliente) {

        Nodo nuevo = new Nodo(cliente);

        if (fin == null)
            frente = fin = nuevo;
        else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }

        tamanio++;
    }

    // DEQUEUE
    public String dequeue() {

        if (isEmpty()) return null;

        String cliente = frente.cliente;
        frente = frente.siguiente;

        if (frente == null) fin = null;

        tamanio--;
        return cliente;
    }

    public boolean isEmpty() { return frente == null; }

    public String peek() { return isEmpty()? null : frente.cliente; }

    public int tamanio() { return tamanio; }

    public void mostrarFila() {
        Nodo actual = frente;
        System.out.print("Fila -> ");
        while (actual != null) {
            System.out.print("[" + actual.cliente + "] ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    /*====================================================
                E4.1 POSICIÓN DEL CLIENTE
    ====================================================*/
    public int posicion(String cliente) {

        Nodo actual = frente;
        int pos = 1;

        while (actual != null) {
            if (actual.cliente.equals(cliente))
                return pos;
            actual = actual.siguiente;
            pos++;
        }
        return -1; // no existe
    }

    /*====================================================
                E4.2 SALTAR TURNO
    ====================================================*/
    public void saltarTurno() {

        if (tamanio <= 1) return;

        Nodo castigado = frente;
        frente = frente.siguiente;

        fin.siguiente = castigado;
        castigado.siguiente = null;
        fin = castigado;

        System.out.println("Cliente castigado pasa al final.");
    }
}


/*====================================================
        E4.3 COLA CON PRIORIDAD (VIP)
====================================================*/
class ColaPrioridad {

    private SistemaTurnos vip = new SistemaTurnos();
    private SistemaTurnos normal = new SistemaTurnos();

    public void enqueue(String cliente, boolean esVIP) {

        if (esVIP)
            vip.enqueue(cliente);
        else
            normal.enqueue(cliente);
    }

    public String dequeue() {

        if (!vip.isEmpty())
            return vip.dequeue();

        return normal.dequeue();
    }

    public void mostrar() {
        System.out.println("VIP:");
        vip.mostrarFila();
        System.out.println("Normal:");
        normal.mostrarFila();
    }
}


/*====================================================
        E4.4 SIMULACIÓN BANCO AGRARIO YOPAL
====================================================*/
class BancoAgrario {

    public static void simulacion() {

        SistemaTurnos fila = new SistemaTurnos();

        for (int i = 1; i <= 8; i++)
            fila.enqueue("Cliente" + i);

        System.out.println("\nInicio jornada:");
        fila.mostrarFila();

        int ronda = 1;

        while (!fila.isEmpty()) {

            System.out.println("\nRonda " + ronda);

            for (int i = 0; i < 2; i++) {
                String atendido = fila.dequeue();
                if (atendido != null)
                    System.out.println("Atendido -> " + atendido);
            }

            fila.mostrarFila();
            ronda++;
        }
    }
}


/*====================================================
        E4.5 COLA CIRCULAR (BUFFER)
====================================================*/
class ColaCircular {

    private String[] datos;
    private int frente = 0;
    private int fin = 0;
    private int size = 0;
    private int capacidad;

    public ColaCircular(int capacidad) {
        this.capacidad = capacidad;
        datos = new String[capacidad];
    }

    public void enqueue(String valor) {

        if (size == capacidad) {
            System.out.println("Buffer lleno");
            return;
        }

        datos[fin] = valor;
        fin = (fin + 1) % capacidad;
        size++;
    }

    public String dequeue() {

        if (size == 0) return null;

        String v = datos[frente];
        frente = (frente + 1) % capacidad;
        size--;
        return v;
    }

    public void mostrar() {

        System.out.print("Buffer -> ");

        for (int i = 0; i < size; i++) {
            System.out.print("[" +
                datos[(frente + i) % capacidad] + "] ");
        }
        System.out.println();
    }
}


/*====================================================
        E4.6 COLA USANDO DOS PILAS
====================================================*/
/*
LOGICA:

PilaEntrada → recibe elementos
PilaSalida  → entrega elementos

Cuando se necesita dequeue y la pilaSalida está vacía,
se pasan TODOS los elementos desde pilaEntrada hacia
pilaSalida invirtiendo el orden.

Esto convierte LIFO + LIFO = FIFO.
*/

class ColaConPilas {

    private Stack<String> entrada = new Stack<>();
    private Stack<String> salida = new Stack<>();

    public void enqueue(String dato) {
        entrada.push(dato);
    }

    public String dequeue() {

        if (salida.isEmpty()) {

            while (!entrada.isEmpty())
                salida.push(entrada.pop());
        }

        if (salida.isEmpty()) return null;

        return salida.pop();
    }
}