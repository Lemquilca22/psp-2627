package ejercicio2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread mecanico = new Thread(new Mecanico("Mecanico",10,100),"Mecanico");
        Thread chapa = new Thread(new Chapa("Chapa",8,55),"Chapa");
        Thread pintura = new Thread(new Pintura("Pintura",6,55),"Pintura");

        System.out.println("Abriendo taller\n");

        mecanico.start();
        chapa.start();
        pintura.start();

        mecanico.join();
        chapa.join();
        pintura.join();

        System.out.println("\nCerrando taller");
    }
}
