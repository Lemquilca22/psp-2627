package ejercicio2.practicar;

public abstract class Plantilla implements Runnable{
    protected final String nombre;
    protected final long milisegundos;
    protected final int veces;

    public Plantilla(String nombre, long milisegundos, int veces) {
        this.nombre = nombre;
        this.milisegundos = milisegundos;
        this.veces = veces;
    }

    @Override
    public void run(){
        try {
            System.out.println(nombre+" cumplo mis funciones cada "+milisegundos+" ms");
            for (int i = 0; i < veces; i++) {
                this.work();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    abstract protected void work() throws InterruptedException;
}
