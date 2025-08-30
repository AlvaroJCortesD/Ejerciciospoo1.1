public class MainEstudiantes {
    public static void main(String[] args) {

        System.out.println("\n=== ESTUDIANTE ===");
        Estudiante estudiante = Estudiante.peticion();
        estudiante.verificarAprobacion();
    }
}
