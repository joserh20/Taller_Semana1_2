package caso2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        try {
            // Creación de cuentas de prueba
            CuentaBancaria c1 = new CuentaBancaria(0.0);
            CuentaBancaria c2 = new CuentaBancaria(0.0);

            System.out.println("Cuentas creadas globalmente: " + CuentaBancaria.getContadorCuentas());

            // Depósito en la Cuenta 1 
            System.out.println("Ingrese monto a depositar en la Cuenta " + c1.getNumeroCuenta() + ": ");
            double montoDepositar = teclado.nextDouble();
            c1.depositar(montoDepositar);
            System.out.println("Depósito exitoso. Nuevo saldo Cuenta " + c1.getNumeroCuenta() + ": S/. " + c1.getSaldo());
            //Depósito en la Cuenta 2
            System.out.println("Ingrese el monto a depositar en la cuenta" + c2.getNumeroCuenta()+ " :");
            double montoDepositar1 = teclado.nextDouble();
            c2.depositar(montoDepositar1);
            System.out.println("Deposito exitoso.Nuveo saldo Cuenta " +c2.getNumeroCuenta() + ":S/ ." + c2.getSaldo());
            
            // Retiro en la Cuenta 1
            System.out.println("Ingrese monto a retirar de la Cuenta " + c1.getNumeroCuenta() + ": ");
            double montoRetirarC1 = teclado.nextDouble();
            c1.retirar(montoRetirarC1);
            System.out.println("Retiro exitoso. Nuevo saldo Cuenta " + c1.getNumeroCuenta() + ": S/. " + c1.getSaldo());

            // Retiro en la Cuenta 2 
            System.out.println("Ingrese monto a retirar de la Cuenta " + c2.getNumeroCuenta() + ": ");
            double montoRetirarC2 = teclado.nextDouble();
            c2.retirar(montoRetirarC2);
            System.out.println("Retiro exitoso. Nuevo saldo Cuenta " + c2.getNumeroCuenta() + ": S/. " + c2.getSaldo());

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un valor numérico válido.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Operación fallida: " + e.getMessage());
        } finally {
            teclado.close();
        }
    }
}

