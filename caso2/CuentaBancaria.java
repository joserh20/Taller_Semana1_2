package caso2;

public class CuentaBancaria {
	    private double saldo; 

	    private int numeroCuenta;   
	    // Atributo de clase (Compartido por todas las instancias) 
	    private static int contadorCuentas = 0; 
	    public CuentaBancaria(double saldoInicial) { 
	        if (saldoInicial < 0) { 
	            throw new IllegalArgumentException("El saldo inicial no puede ser negativo."); 
	        } 
	        this.saldo = saldoInicial; 
	        contadorCuentas++; // Incrementa cada vez que nace una cuenta 
	        this.numeroCuenta = contadorCuentas; 
	    } 
	    public void depositar(double monto) { 
	        if (monto <= 0) { 
	            throw new IllegalArgumentException("El monto a depositar debe ser mayor a cero."); 
	        } 
	        this.saldo += monto; 
	    } 
	    public void retirar(double monto) throws Exception { 
	        if (monto <= 0) { 
	            throw new IllegalArgumentException("El monto a retirar debe ser mayor a cero."); 
	        } 
	        if (monto > this.saldo) { 
	            // Excepción personalizada o genérica para evitar saldos negativos 
	            throw new Exception("Fondos insuficientes en la cuenta N.º " + numeroCuenta); 
	        } 
	        this.saldo -= monto; 
	    } 
	  	    public double getSaldo() { return saldo; } 
	    public int getNumeroCuenta() { return numeroCuenta; } 
	     	    // Método estático para acceder al contador estático 
	    public static int getContadorCuentas() { 
	        return contadorCuentas; 
	    }	}
			


