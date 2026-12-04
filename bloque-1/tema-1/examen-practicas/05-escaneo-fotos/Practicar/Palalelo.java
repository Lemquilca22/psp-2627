package Practicar;

public class Palalelo {
    public static void main(String[] args) throws InterruptedException {
        long[]resultados=new long[Talea.TOTAL_TAREAS];
        Tlozo[] tlozos=new Tlozo[Talea.HILOS];
        Thread[] threads=new Thread[Talea.HILOS];
        long inicio=System.nanoTime();
        for (int i = 0; i < Talea.HILOS; i++) {
            int desde=(i*Talea.TAREAS_HILO+1);
            int hasta=(desde+Talea.TAREAS_HILO-1);
            tlozos[i]=new Tlozo(i+1,desde,hasta);
            threads[i]=new Thread(tlozos[i],"hilo id: "+i+1);
            threads[i].start();
        }
        for (Thread hilo: threads){
            hilo.join();
        }
        for (Tlozo tlozo: tlozos){
            guardar(resultados,tlozo);
        }
        long ms= (System.nanoTime()-inicio)/1_000_000;
        Secuenchial.informar(resultados,ms);

    }
    public static void guardar(long[]resultados,Tlozo tlozo){
        for (int i = 0; i < tlozo.parcial.length; i++) {//600
            resultados[tlozo.desde-1+i]+=tlozo.parcial[i];
            //1-1+0=0 -- 1-1+1=1 -- 1-   0 a 99
            //101-1+0=100 -- 101-1+1=101 100 a 199
        }
    }



}
