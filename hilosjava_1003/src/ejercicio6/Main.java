package ejercicio6;

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MiHilo());

        t1.start();

        while (t1.isAlive()){
            System.out.println("El hilo sigue trabajando");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        System.out.println("El hilo ha terminado");
    }
}
