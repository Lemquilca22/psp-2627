package ejercicio5;

public class Secuencial {
    public static void main(String[] args) throws InterruptedException {
        long[]resultados = new long[Task.TOTAL_TAREAS];
        long inicio=System.nanoTime();
        for (int i = 1; i <= Task.TOTAL_TAREAS; i++) {
            resultados[i-1]= Task.escanear(i-1);
            if (i%100==0){
                System.out.println("Tarea numero: "+i+"/"+"600 realizada");
            }
        }
        long finish=(System.nanoTime()-inicio)/1_000_000;
        informar(resultados, finish);

    }
    public static void informar(long[] resultados, long ms){
        long suma=Task.sumar(resultados);
        System.out.println("He tardado: "+ms+"ms");
        System.out.println("He escaneado "+resultados.length+" documentos");
        System.out.println("Han sido escaneados correctamente "+suma);
    }
}
