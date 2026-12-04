package ejercicio4.practicar;

import ejercicio4.Semaforo;

public class C1 implements Runnable{
    private String nombre;
    private S1 semaforo;

    public C1(String nombre, S1 semaforo) {
        this.nombre = nombre;
        this.semaforo = semaforo;
    }

    @Override
    public void run(){
        try {
            semaforo.esperarVerde(nombre);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
