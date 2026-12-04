package ejercicio4.practicar;

public class S1 {
    private boolean verde=false;

    public synchronized void esperarVerde(String nombre) throws InterruptedException {
        while (!verde){
            wait();
        }
        System.out.println("El "+nombre+ " ha arrancado");

    }
    public synchronized void ponerVerdeConNotify(){
        verde=true;
        notify();
    }
    public synchronized void ponerVerdeConNotifyAll(){
        verde=true;
        notifyAll();
    }
    public synchronized void liberarCoches(){
        verde=true;
        System.out.println("Notify de limpieza");
        notifyAll();
    }

}
