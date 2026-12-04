package ejercicio4.practicar;

public class OP implements Runnable{
    private S1 semaforo;
    private boolean aTodos;

    public OP(S1 semaforo, boolean aTodos) {
        this.semaforo = semaforo;
        this.aTodos = aTodos;
    }

    @Override
    public void run(){
        try {
            Thread.sleep(250);
            if (aTodos){
                semaforo.ponerVerdeConNotifyAll();
            } else {
                semaforo.ponerVerdeConNotify();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
