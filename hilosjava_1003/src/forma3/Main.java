package forma3;

public class Main {
    public static void main(String[] args) {

        // (parametros) -> {código}

        Thread hilo = new Thread(() -> {
            System.out.println("Hola desde el hilo lambda");
        });

        hilo.start();
    }
}
