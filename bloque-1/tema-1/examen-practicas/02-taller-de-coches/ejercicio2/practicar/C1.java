package ejercicio2.practicar;

import ejercicio2.Chapa;

public  class C1 extends Plantilla{
    public C1(String nombre, long milisegundos, int veces){super(nombre,milisegundos,veces);}
    protected void work() throws InterruptedException{
        Thread.sleep(this.milisegundos);
        System.out.println(this.nombre+ "coche enchapado");
    }
}
