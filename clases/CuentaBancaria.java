package clases;
import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

    private int generarNumeroCuenta(){
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public Persona titular(){
        return titular;
    }

    public void setTitular(Persona titular){
        this.titular = titular;
    }

    public int getNumeroCuenta(){
        return numeroCuenta;
    }

    public void depositar(double monto){
        if (monto > 0){
            saldo+=monto;
            System.out.println("Depósito exitoso de $" + monto + " en cuenta " + numeroCuenta);
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public void retirar(double monto){
        if (monto > 0 && saldo >= monto){
            saldo-=monto;
            System.out.println("Retiro exitoso de $" + monto + " en cuenta " + numeroCuenta);
        } else {
            System.out.println("Fondos insuficientes o monto inválido.");
        }
    }

    public void despliegaInformacion(){
        System.out.println("Número de cuenta " + numeroCuenta + " | Saldo: $" + saldo);
        System.out.println("Titular");
        titular.despliegaInformacion();
    }

    public static void imprimeInformacionDeTodasLasCuentas(){
        System.out.println("\n Información de todas las cuentas ");
        for (CuentaBancaria cuenta : listaDeCuentasBancarias){
            cuenta.despliegaInformacion();
            System.out.println("-----------------------------");
        }
    }
}
