package ejercicio4.practicar;

import ejercicio4.Semaforo;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        S1 semaforo=new S1();
        Thread operario = new Thread(new OP(semaforo,false),"operario");
        Thread coche1 = new Thread(new C1("coche1",semaforo),"coche1");
        Thread coche2 = new Thread(new C1("coche2",semaforo),"coche2");
        Thread coche3 = new Thread(new C1("coche3",semaforo),"coche3");

        System.out.println("3 coches esperan a que la luz cambie a verde");
        coche1.start();
        coche2.start();
        coche3.start();
        operario.start();

        Thread.sleep(400);
        semaforo.liberarCoches();

        coche1.join();
        coche2.join();
        coche3.join();
        operario.join();


    }
}
