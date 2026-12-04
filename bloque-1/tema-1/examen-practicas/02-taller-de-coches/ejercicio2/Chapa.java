package ejercicio2;

public class Chapa extends Trabajador{

    public Chapa(String nombre, long milisegundos, int veces) {
        super(nombre,milisegundos,veces);
    }
    protected void work() throws InterruptedException {
        Thread.sleep(this.milisegundos);
        System.out.println(this.nombre+": Coche enchapado");
    }
}
