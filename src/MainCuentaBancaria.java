public class MainCuentaBancaria {
    public static void main(String[] args) {

        System.out.println("\n=== CUENTA BANCARIA ===");
        CuentaBancaria cuenta = new CuentaBancaria("Ana López", 500);
        cuenta.depositar(200);
        cuenta.retirar(1000);
        cuenta.retirar(300);
    }

}
