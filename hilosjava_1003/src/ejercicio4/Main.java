package ejercicio4;

public class Main {
    public static void main(String[] args) {
        Descarga d1 = new Descarga("Archivo1.zip");
        Descarga d2 = new Descarga("Video.mp4");
        Descarga d3 = new Descarga("Juego.exe");

        Thread t1 = new Thread(d1);
        Thread t2 = new Thread(d2);
        Thread t3 = new Thread(d3);

        t1.start();
        t2.start();
        t3.start();
    }
}
