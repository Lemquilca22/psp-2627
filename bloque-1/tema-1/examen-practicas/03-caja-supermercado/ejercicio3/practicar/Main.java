package ejercicio3.practicar;

public class Main {
    private final static int NUMERO_VECES=2000;
    public static void main(String[] args) throws InterruptedException {
        Caja caja = new Caja();
        Thread cajera1 = new Thread(new Cajera("Cajera 1",NUMERO_VECES,caja),"Cajera 1");
        Thread cajera2 = new Thread(new Cajera("Cajera 2",NUMERO_VECES,caja),"Cajera 2");
        System.out.println("Numero esperado: "+NUMERO_VECES*2);
        cajera1.start();
        cajera2.start();

        cajera1.join();
        cajera2.join();
        System.out.println("Resultado real: "+caja.getTotal());
    }

}
