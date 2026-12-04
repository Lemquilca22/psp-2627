package ejercicio2;

public class Mecanico extends Trabajador{

    public Mecanico(String nombre, long milisegundos, int veces) {
        super(nombre, milisegundos, veces);
    }

    protected void work() throws InterruptedException {
        Thread.sleep(this.milisegundos);
        System.out.println(this.nombre+": Coche reparado!");
    }
}
