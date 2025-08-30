public class CuentaBancaria {
    String titular;
    double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
        System.out.println("Se depositaron $" + cantidad + ". Saldo actual: $" + saldo);
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Se retiraron $" + cantidad + ". Saldo actual: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
}
