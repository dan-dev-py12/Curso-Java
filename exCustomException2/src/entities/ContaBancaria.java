package entities;

import exceptions.SaldoInsuficienteException;

public class ContaBancaria {

	private int numeroConta;
	private String titular;
	private double saldo;
	
	public ContaBancaria(int numeroConta, String titular, double saldo) {
		super();
		this.numeroConta = numeroConta;
		this.titular = titular;
		this.saldo = saldo;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(int numeroConta) {
		this.numeroConta = numeroConta;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		}
		else {
			System.out.println("Valor invalido");
		}
	}
	
	public void sacar(double valor) throws SaldoInsuficienteException {
		if (valor > 0 && valor <= saldo ) {
			saldo -= valor;
		}
		else if (valor > saldo) {
			throw new SaldoInsuficienteException("Saldo insuficiete!");
		}
		else {
			System.out.println("Dado invalido!");
		}
	}
	
	
	
	
}
