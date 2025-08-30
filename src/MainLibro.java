public class MainLibro {
    public static void main(String[] args) {

        System.out.println("\n=== LIBRO ===");
        Libro libro = new Libro("El Quijote", "Miguel de Cervantes", 863);
        System.out.println(libro.descripcion());
    }
}
