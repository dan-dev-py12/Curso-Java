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
		if (valor > 0 ) {
			saldo += valor;
			System.out.println("Deposito realiado no valor de R$  " + valor);
		}else {
			System.out.println("Valor para deposito invalido!");
		}
	}
	public void sacar(double valor) {
		if(valor > 0 && valor <= saldo){
			saldo -=valor;
			System.out.printf("Saque de R$ %.2f%n",valor);
		}else {
			System.out.println("Valor invalido para saque");
		}
	}
	public void consultarSaldo() {
		System.out.printf("titular: %s%n",titular);
		System.out.println("Saldo: " + getSaldo());
	}
	
	
}
