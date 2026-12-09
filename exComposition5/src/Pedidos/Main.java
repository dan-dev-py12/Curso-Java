package Pedidos;

import produto.Produto;

public class Main {

	public static void main(String[] args) {
		
		Produto P1 = new Produto("Notebook", 3544.70,4);
		Pedido P01 = new Pedido(1,P1);
		
		P01.calculartotal();
		P01.calcularDesconto();
		
	}

}
