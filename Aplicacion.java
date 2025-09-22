import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args) {
        Persona p1 = new Persona("Robert", 43);
        Persona p2 = new Persona("Philip", 13);
        Persona p3 = new Persona("Juan", 63);

        CuentaBancaria c1 = new CuentaBancaria(5000, p1);
        CuentaBancaria c2 = new CuentaBancaria(50000, p2);
        CuentaBancaria c3 = new CuentaBancaria(9500, p3);

        c1.depositar(5000);
        c1.retirar(12000);
        System.out.println("\n");

        c2.depositar(100000);
        c2.retirar(50000);
        System.out.println("\n");

        c3.depositar(1000);
        System.out.println("\n");

        System.out.println("Cuenta " + c1.getNumeroCuenta() + ": $" + c1.getSaldo());
        System.out.println("Cuenta " + c2.getNumeroCuenta() + ": $" + c2.getSaldo());
        System.out.println("Cuenta " + c3.getNumeroCuenta() + ": $" + c3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
