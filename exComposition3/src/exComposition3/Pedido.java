package exComposition3;

public class Pedido {

	private int numeroPedido;
	private Produto produto;
	
	
	
	public Pedido(int numeroPedido, Produto produto) {
		this.numeroPedido = numeroPedido;
		this.produto = produto;
	}
	

	public int getNumeroPedido() {
		return numeroPedido;
	}


	public void setNumeroPedido(int numeroPedido) {
		this.numeroPedido = numeroPedido;
	}


	public Produto getProduto() {
		return produto;
	}



	public void calcularTotal() {
		produto.calcularSubtotal();
	}
	
	public void calcularDesconto() {
		 
		double desc = 0.10 * (produto.getPreco() * produto.getQuantidade());
		System.out.println("Desconto 10%: "+ desc);
	}
	
	public void exibirPedido() {
		System.out.printf("Numero do Pedido: %d%n",numeroPedido);
		System.out.printf("Produto -> %s%n",produto);
	}
	
}
