package application;

import entities.ContaBancaria;

public class Program {

	public static void main(String[] args) {
		
		ContaBancaria c1 = new ContaBancaria("Daniel",100);
		c1.depositar(900);
		c1.sacar(100);
		
		System.out.println("Saldo: "+c1.getSaldo());
		
		c1.depositar(10);
		c1.sacar(-990);
	}

}
