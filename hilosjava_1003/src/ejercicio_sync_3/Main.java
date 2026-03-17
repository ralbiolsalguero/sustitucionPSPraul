package ejercicio_sync_3;

public class Main {
    public static void main(String[] args) {
        Bano bano = new Bano();

        Thread h1 = new Thread(new Persona(bano, "Persona 1"));
        Thread h2 = new Thread(new Persona(bano, "Persona 2"));
        Thread h3 = new Thread(new Persona(bano, "Persona 3"));
        Thread h4 = new Thread(new Persona(bano, "Persona 4"));
        Thread h5 = new Thread(new Persona(bano, "Persona 5"));

        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();
    }
}
