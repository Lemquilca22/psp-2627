package Practicar;

public class Talea {
    public static final int TOTAL_TAREAS=600;
    public static final int HILOS=6;
    public static final int TAREAS_HILO=TOTAL_TAREAS/HILOS;

    public static long suma() throws InterruptedException {
        Thread.sleep(20);
        return 1;
    }
    public static long getTotal(long[]resultados){
        long suma=0;
        for (int i = 0; i < resultados.length; i++) {
            suma+=resultados[i];
        }
        return suma;
    }
}
