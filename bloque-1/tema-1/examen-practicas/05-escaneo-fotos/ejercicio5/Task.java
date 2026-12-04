package ejercicio5;

public class Task {
    public static final int TOTAL_TAREAS=600;
    public static final int HILOS=6;
    public static final int TAREAS_X_HILO=TOTAL_TAREAS/HILOS;

    public static long escanear(int numero) throws InterruptedException {
        Thread.sleep(20);
        return 1;
    }
    public static long sumar(long[] resultados){//recorre cada posicion del array
        int suma=0;
        for (int i = 0; i < resultados.length; i++) {
            suma+=resultados[i];
        }
        return suma;
    }
}
