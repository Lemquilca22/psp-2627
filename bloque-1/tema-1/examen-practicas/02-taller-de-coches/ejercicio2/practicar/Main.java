package ejercicio2.practicar;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread chapa = new Thread(new C1("Chapa",15,6),"Chapa");
        chapa.start();
        chapa.join();
    }
}
