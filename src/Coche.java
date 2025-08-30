
    import java.util.Scanner;

    public class Coche {
        String marca;
        String modelo;
        int ano;

        public Coche(String marca, String modelo, int ano) {
            this.marca = marca;
            this.modelo = modelo;
            this.ano = ano;
        }

        public void mostrarInfo() {
            System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + ano);
        }


        public static Coche peticion() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Ingrese la marca del coche: ");
            String marca = sc.nextLine();

            System.out.print("Ingrese el modelo del coche: ");
            String modelo = sc.nextLine();

            System.out.print("Ingrese el año del coche: ");
            int ano = sc.nextInt();

            return new Coche(marca, modelo, ano);
        }
    }


