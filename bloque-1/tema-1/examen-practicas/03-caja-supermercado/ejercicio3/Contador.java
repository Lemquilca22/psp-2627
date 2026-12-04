package ejercicio3;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Contador {

    private int articulos=0;
    Lock lock = new ReentrantLock();

    public void cobrar() throws InterruptedException {
        Thread.sleep(200);
        try {
            lock.lock();
            articulos++;
        } finally {
            lock.unlock();
        }


    }
    public int getArticulos(){
        return articulos;
    }

}
