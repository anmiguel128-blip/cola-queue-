public class Main {

    public static void main(String[] args) {

        System.out.println("=== E4.1 y E4.2 ===");

        SistemaTurnos fila = new SistemaTurnos();
        fila.enqueue("Juan");
        fila.enqueue("Maria");
        fila.enqueue("Carlos");
        fila.enqueue("Ana");

        fila.mostrarFila();

        System.out.println("Posición Maria: " +
                fila.posicion("Maria"));

        fila.saltarTurno();
        fila.mostrarFila();


        System.out.println("\n=== E4.3 COLA PRIORIDAD ===");

        ColaPrioridad cp = new ColaPrioridad();
        cp.enqueue("Pedro", false);
        cp.enqueue("VIP1", true);
        cp.enqueue("Luis", false);
        cp.enqueue("VIP2", true);

        cp.mostrar();


        System.out.println("\n=== E4.4 BANCO AGRARIO ===");
        BancoAgrario.simulacion();


        System.out.println("\n=== E4.5 COLA CIRCULAR ===");

        ColaCircular cc = new ColaCircular(5);
        cc.enqueue("A");
        cc.enqueue("B");
        cc.enqueue("C");

        cc.mostrar();

        cc.dequeue();
        cc.enqueue("D");
        cc.enqueue("E");

        cc.mostrar();


        System.out.println("\n=== E4.6 COLA CON PILAS ===");

        ColaConPilas cola = new ColaConPilas();
        cola.enqueue("Uno");
        cola.enqueue("Dos");
        cola.enqueue("Tres");

        System.out.println(cola.dequeue());
        System.out.println(cola.dequeue());
    }
}
