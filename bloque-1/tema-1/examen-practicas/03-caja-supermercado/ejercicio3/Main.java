package ejercicio3;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Contador contador=new Contador();
        Thread cajera1 = new Thread(new Incrementador(contador,10),"Berta");
        Thread cajero2 = new Thread(new Incrementador(contador,20),"Lex");
        Thread cajero3 = new Thread(new Incrementador(contador,30),"Javi");
        Thread cajero4 = new Thread(new Incrementador(contador,40),"Hugo");

        long tiempoInicial = System.currentTimeMillis();
        cajera1.start();
        cajero2.start();
        cajero3.start();
        cajero4.start();
        cajera1.join();
        cajero2.join();
        cajero3.join();
        cajero4.join();
        long tiempoFinal = System.currentTimeMillis();

        System.out.println("Resultado esperado: "+100);
        System.out.println("Resultado final: "+contador.getArticulos());
        System.out.println("Tiempo total: "+(tiempoFinal-tiempoInicial));
    }

}
