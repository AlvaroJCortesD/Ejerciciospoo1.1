import java.util.Scanner;

public class Estudiante {
    String nombre;
    String matricula;
    double promedio;

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public void verificarAprobacion() {
        if (promedio >= 70) {
            System.out.println(nombre + " ha aprobado con promedio de " + promedio);
        } else {
            System.out.println(nombre + " no aprobó. Promedio: " + promedio);
        }
    }

    public static Estudiante peticion() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la matrícula del estudiante: ");
        String matricula = sc.nextLine();

        System.out.print("Ingrese el promedio del estudiante: ");
        double promedio = sc.nextDouble();

        return new Estudiante(nombre, matricula, promedio);
    }
}
