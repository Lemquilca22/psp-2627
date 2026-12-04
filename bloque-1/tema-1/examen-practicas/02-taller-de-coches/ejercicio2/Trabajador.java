package ejercicio2;

public abstract class Trabajador implements Runnable{
    protected final String nombre;
    protected final long milisegundos;
    private final int veces;

    public Trabajador(String nombre, long milisegundos, int veces) {
        this.nombre = nombre;
        this.milisegundos = milisegundos;
        this.veces = veces;
    }

    @Override
    public void run(){
        try {
            System.out.println( nombre +" cumplo mis funciones cada "+ milisegundos+ " ms...");
            for (int i = 0; i < veces; i++) {
                this.work();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + nombre + "] me interrumpieron mientras hacia mis funciones");
        }
    }
     abstract protected void work() throws InterruptedException;
}
