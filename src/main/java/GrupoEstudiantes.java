import java.util.concurrent.Semaphore;

public class GrupoEstudiantes extends Thread{

    private static final Semaphore llaves = new Semaphore(12, true);
    private final int numeroGrupo;

    public GrupoEstudiantes(int numeroGrupo){
       this.numeroGrupo = numeroGrupo;
    }

    @Override
    public void run() {
        try {
            System.out.println("Grupo " + numeroGrupo + " esperando llave..");
            llaves.acquire();
            System.out.println("Grupo " + numeroGrupo + " ocupa sala. Llaves disponibles: " + llaves.availablePermits());

            Thread.sleep(2000);

            System.out.println("Grupo " + numeroGrupo + " devuelve llave.");
            llaves.release();
            System.out.println("Llaves disponible tras devolución: " + llaves.availablePermits());
        } catch (InterruptedException e ) {
            Thread.currentThread().interrupt();
        }
    }

}
