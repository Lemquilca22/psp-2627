package Practicar;

public class Tlozo implements Runnable{
    int id;
    int desde;
    int hasta;
    long[] parcial;
    public Tlozo(int id,int desde,int hasta){
        this.id=id;
        this.desde=desde;
        this.hasta=hasta;
        this.parcial=new long[hasta-desde+1];//100
    }
    @Override
    public void run() {
            try {
                for (int i = desde; i <=hasta ; i++) {
                parcial[i-desde]+=Talea.suma();// i va aumentado hasta llegar al "hasta"
                }
                System.out.println("Hilo: "+id+" Listo");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
    }
}
