package ejercicio_sync_3;

import java.util.LinkedList;
import java.util.Queue;

public class Bano {
    //Stack
    //Queue

    private int contadorPersonas = 0;
    private final int CAPACIDAD_MAXIMA = 2;

    private Queue<String> cola = new LinkedList<>();

    public synchronized void entrar(String nombre) {
        cola.add(nombre);
        while (contadorPersonas == CAPACIDAD_MAXIMA || !cola.peek().equals(nombre)) {
            System.out.println(nombre + " esta esperando en la cola");
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(nombre + " fue interrumpido");
            }
        }
        cola.poll();
        contadorPersonas++;
        System.out.println(nombre + "entra al baño. Personas dentro: " + contadorPersonas);
    }

    public synchronized void salir(String nombre){
        contadorPersonas--;
        System.out.println(nombre + "sale del baño. Personas dentro: "+contadorPersonas);
        notifyAll();
    }
}
