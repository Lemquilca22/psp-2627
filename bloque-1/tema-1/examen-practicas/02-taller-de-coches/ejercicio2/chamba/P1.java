package ejercicio2.chamba;

public class P1 extends Chambeador{
    public P1(String nombre, int milisegundos, int veces){
        super(nombre,milisegundos,veces);
    }

    protected void chambeal() throws InterruptedException {
        Thread.sleep(this.milisegundos);
        System.out.println(this.nombre+": Coche pintado");
    }
}
