package ejercicio2.chamba;

public class Maina {
    public static void main(String[] args) throws InterruptedException {
        Thread thread1=new Thread(new P1("pintura",7,6),"pintura");
        thread1.start();
        thread1.join();

    }
}
