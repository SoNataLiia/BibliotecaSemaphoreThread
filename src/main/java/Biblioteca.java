public class Biblioteca {
    static final int TOTAL_SALAS = 15;
    static final int TOTAL_LLAVES = 12;

    public static void main(String[] args) {
        int totalGrupos = 20;

        for (int i = 1; i< totalGrupos; i++){
            new GrupoEstudiantes(i).start();
        }
    }
}
