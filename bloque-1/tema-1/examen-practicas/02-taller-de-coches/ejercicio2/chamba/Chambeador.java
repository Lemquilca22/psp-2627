package ejercicio2.chamba;

public abstract class Chambeador implements Runnable {
    protected String nombre;
    protected int milisegundos;
    protected int veces;

    public Chambeador(String nombre, int milisegundos, int veces){
        this.nombre=nombre;
        this.milisegundos= milisegundos;
        this.veces=veces;
    }

    @Override
    public void run(){
            try {
                for (int i = 0; i < veces; i++) {
                chambeal();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
    }

    abstract protected void chambeal()throws InterruptedException;

}
