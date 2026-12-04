package ejercicio3.practicar;

public class Cajera implements Runnable {
    private String nombre;
    private int veces;
    private Caja caja;

    public Cajera(String nombre, int veces, Caja caja) {
        this.nombre = nombre;
        this.veces = veces;
        this.caja = caja;
    }

    @Override
    public void run(){
        for (int i = 0; i < veces; i++) {
            caja.cobrar();
        }

    }
}
