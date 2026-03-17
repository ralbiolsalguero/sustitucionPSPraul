package ejercicio8;

public class Main {
    public static void main(String[] args) {
        Impresora impresora = new Impresora();

        Thread t1 = new Thread(new MiHilo(impresora, "usuario 1"));
        Thread t2 = new Thread(new MiHilo(impresora, "usuario 2"));
        Thread t3 = new Thread(new MiHilo(impresora, "usuario 3"));

        t1.start();
        t2.start();
        t3.start();
    }
}
