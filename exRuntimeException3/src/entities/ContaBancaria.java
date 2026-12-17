package entities;

public class ContaBancaria {

	private String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldo) {
		super();
		this.titular = titular;
		this.saldo = saldo;
	}

	public String getTitular() {
		return titular;
	}


	public double getSaldo() {
		return saldo;
	}

	public void depositar(double valor) {
		if (valor <= 0) {
			throw new IllegalArgumentException("Valor invalido");
		}
		saldo += valor;
		System.out.printf("Deposito no valor de %.2f efetuado%n",valor);
	}
	
	public void sacar(double valor) {
		if (valor <=0) {
			throw new IllegalArgumentException("Valor invalido");
		}
		else if(valor > saldo) {
			throw new IllegalStateException("Saldo insuficiente");
		}
		saldo -= valor;
		System.out.printf("Saque no valor de %.2f efetuado%n",valor);
	}
	
}
