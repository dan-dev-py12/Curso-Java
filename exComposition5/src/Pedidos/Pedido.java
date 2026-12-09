package Pedidos;

import produto.Produto;

public class Pedido {

	private int numeroPedido;
	private Produto produto;
	
	
	
	public int getNumeroPedido() {
		return numeroPedido;
	}

	public void setNumeroPedido(int numeroPedido) {
		this.numeroPedido = numeroPedido;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Pedido(int numeroPedido, Produto produto) {
		super();
		this.numeroPedido = numeroPedido;
		this.produto = produto;
	}

	public void calculartotal() {
		double total = produto.calcularSubtotal();
		System.out.printf("Total do pedido: %.2f%n",total);
		
	}
	
	public void calcularDesconto() {
		double total = produto.calcularSubtotal();
		double desconto = 0.20 * total;
		double totalComDesconto = total - desconto;
		
		System.out.printf("Desconto de 20%%:  %.2f%n",desconto);
		System.out.printf("Total a pagar: %.2f%n",totalComDesconto);
	}
	
}
