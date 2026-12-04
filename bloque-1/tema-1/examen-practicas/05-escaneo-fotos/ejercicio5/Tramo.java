package ejercicio5;

public class Tramo implements Runnable {
    int id;
    int desde;
    int hasta;
    long[] parcial;

    public Tramo(int id, int desde, int hasta){
        this.id=id;
        this.desde=desde;
        this.hasta=hasta;
        this.parcial=new long[hasta-desde+1];//100-1+1=100
    }

    @Override
    public void run() {

            try {
                for (int i = desde; i <= hasta; i++) {//1 - 100
                parcial[i-desde]=Task.escanear(i);//0-99 o 100-199
                }
                System.out.println("hilo-"+id+" listo");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

