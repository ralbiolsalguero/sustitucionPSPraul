package ejercicio_sync_2;

public class Hombre implements Runnable{
    private Bano bano;
    private String nombre;

    public Hombre(Bano bano, String nombre){
        this.bano = bano;
        this.nombre = nombre;
    }

    @Override
    public void run() {

        bano.entrarHombre(nombre);

        try {
            Thread.sleep((int) (Math.random() * 2000 + 1000));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        bano.salirHombre(nombre);
    }
}
