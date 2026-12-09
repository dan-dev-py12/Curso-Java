package exComposition3;

public class Main {

	public static void main(String[] args) {
		
		Produto P1 = new Produto("Celular",1500, 2);
		Pedido P01 = new Pedido(001,P1);
		
		P01.exibirPedido();
		System.out.println("-------------------------");
		P01.calcularTotal();
		P01.calcularDesconto();

	}

}
