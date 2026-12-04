package Practicar;

public class Secuenchial {
    public static void main(String[] args) throws InterruptedException {

        long[] resultados=new long[Talea.TOTAL_TAREAS];

        long inicio=System.nanoTime();
        for (int i = 1; i <= Talea.TOTAL_TAREAS; i++) {
            resultados[i-1]+=Talea.suma();
            if (i%100==0){
                System.out.println("Tarea: "+i+"/600 realizada");
            }
        }
        long tiempoFinal =(System.nanoTime()-inicio)/1_000_000;

        informar(resultados,tiempoFinal);

    }
    public static void informar(long[]resultados, long ms){
        long suma=Talea.getTotal(resultados);
        System.out.println("Tiempo final: "+ms);
        System.out.println("Resultados obtenidos: "+ suma);
    }
}
