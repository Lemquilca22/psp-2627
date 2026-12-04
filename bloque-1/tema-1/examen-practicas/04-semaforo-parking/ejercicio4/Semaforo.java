package ejercicio4;

public class Semaforo {
    private boolean verde = false;
    private int despertados=0;

    public synchronized void esperar(String nombre) throws InterruptedException {
        while (!verde){
            System.out.println(nombre+ " Esperando a que cambie a luz verde");
            wait();
        }
    }
    public synchronized void conNotify(){
        verde=true;
        notify();
        System.out.println("Arrancaron "+despertados+" coches");
    }

    public synchronized void conNotifyAll(){
        verde=true;
        notifyAll();
        System.out.println("Arrancaron "+despertados+" coches");
    }
    public int getDespertados(){
        return despertados;
    }
    public synchronized void limpiarNoArrancados(){
        verde=true;
        notifyAll();
        System.out.println("Arrancaron "+despertados+" coches");
    }



}
