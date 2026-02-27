package org.ch25.util.mibanco;

import java.text.DateFormat;
import java.util.Date;
import java.util.Random;

import org.ch25.util.Imprimible;
/**
 * La clase CuentaCliente es la clase base para las cuentas del banco.
 * @author alumno
 * @version 1.1
 */
public abstract class CuentaCliente implements Imprimible{
	//Los números de cuenta del banco iniciarán después de 1000
	private static int consecutivo=1000; 
	protected double saldo;
	private int numeroCuenta; 
	private String numeroCliente;
	private Date fechaApertura;
	 private String nombreCliente;

	public CuentaCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	/**
	 * Constructor para crear una cuenta del banco.
	 * @param saldo {double} Saldo inicial de la cuenta.
	 * @param numeroCliente {String} Número del cliente.
	 * @param fechaApertura {Date} Fecha de apertura de la cuenta.
	 * @param nombreCliente {String} Nombre del cliente.
	 */
	public CuentaCliente(double saldo, String numeroCliente, Date fechaApertura,
						 String nombreCliente) {
	    this.saldo = saldo;
	    CuentaCliente.consecutivo++;
	    this.numeroCuenta = CuentaCliente.consecutivo;
	    this.setNombreCliente(nombreCliente);
		this.numeroCliente = numeroCliente;
		if (numeroCliente.equals("0")){ //Se genera un número de cliente aleatorio
			this.numeroCliente =Integer.toString(Math.abs(new Random().nextInt()));
	    }//if numCliente.equals
		this.fechaApertura = fechaApertura;
	}//constructor
	public CuentaCliente(double saldo) {
		this.saldo=saldo;
	}//constructor
	//Los métodos abstract deben ser implementados en la clase que hereda
	public abstract double retiro(double cantidad); 
	public abstract double deposito(double cantidad);
	public abstract double getSaldo();
	
	protected void setSaldo(double saldo) {
		this.saldo = saldo;
	}//setSaldo
	
	public static int getConsecutivo() {
		return consecutivo;
	}//getConsecutivo

	public int getNumeroCuenta() {
		return numeroCuenta;
	}//getNumeroCuenta
/**
	 * Obtiene el número del cliente.
	 * @return {String} Número del cliente.
	 */
	public String getNumeroCliente() {
		return numeroCliente;
	}//getNumeroCliente

	public String getFechaApertura() {
		DateFormat format = 
				       DateFormat.getDateInstance(DateFormat.SHORT);
		return format.format(fechaApertura);
	}//getFechaApertura



	public String toString() {
		return "Saldo=" + saldo + ", Número de Cuenta=" + getNumeroCuenta()
				+ ", Número del Cliente=" + getNumeroCliente()
				+ ", Fecha de Apertura=" + getFechaApertura()
				+ ", Nombre del Cliente=" + getNombreCliente();
	}//toString

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
}//class









