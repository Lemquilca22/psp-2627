package ejercicio5;

public class InParallel {
    public static void main(String[] args) {
        long[]resultados= new long[Task.TOTAL_TAREAS];
        Tramo[] tramos = new Tramo[Task.HILOS];
        Thread[] threads = new Thread[Task.HILOS];

        //Hilo ejecuta cada Tramo
        //Para crear unn hilo necesito un runnable

        for (int i = 0; i < Task.HILOS; i++) {
            //Para crear un TRAMO consultar su constructor
            int desde=(i*Task.TAREAS_X_HILO+1);
            int hasta=(desde + Task.TAREAS_X_HILO-1);
            tramos[i]=new Tramo(i+1,desde,hasta);
            //Para crear un thread necesitas un objeto tramo en específico que está dentro de
            //array tramos
            threads[i]=new Thread(tramos[i],"hilo-1"+(i+1));
        }

    }
}
