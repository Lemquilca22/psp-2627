package ejercicio3;

import java.security.PublicKey;

public class Incrementador implements Runnable {
    private Contador contador;
    private int numeroDeVeces;

    public Incrementador(Contador contador, int numeroDeVeces) {
        this.contador = contador;
        this.numeroDeVeces = numeroDeVeces;
    }

    @Override
    public void run(){
        for (int i = 0; i < numeroDeVeces; i++) {
            try {
                contador.cobrar();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
