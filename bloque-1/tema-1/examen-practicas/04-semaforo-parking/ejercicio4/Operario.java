package ejercicio4;

public class Operario implements Runnable {
    private Semaforo semaforo;
    private boolean aTodos;

    public Operario(Semaforo semaforo, boolean aTodos) {
        this.semaforo = semaforo;
        this.aTodos = aTodos;
    }

    @Override
    public void run(){
        try {
            Thread.sleep(250);
            if (aTodos){
                semaforo.conNotifyAll();
            }else {
                semaforo.conNotify();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
