package ejercicio_sync_2;

import ejercicio7.MiHilo;

public class Main {
    public static void main(String[] args) {
        Bano bano = new Bano();

        Thread h1 = new Thread(new Hombre(bano, "Hombre 1"));
        Thread h2 = new Thread(new Hombre(bano, "Hombre 2"));
        Thread h3 = new Thread(new Hombre(bano, "Hombre 3"));

        Thread m1 = new Thread(new Mujer(bano, "Mujer 1"));
        Thread m2 = new Thread(new Mujer(bano, "Mujer 2"));
        Thread m3 = new Thread(new Mujer(bano, "Mujer 3"));

        h1.start();
        m1.start();
        h2.start();
        m2.start();
        h3.start();
        m3.start();
    }
}
