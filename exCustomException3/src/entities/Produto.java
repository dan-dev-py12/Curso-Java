package entities;

import exception.EstoqueInsuficienteException;

public class Produto {

	private String name;
	private double price;
	private int quantity;
	
	public Produto(String name, double price, int quantity) {
		super();
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void adicionarEstoque(int quantity) {
		if (quantity > 0) {
			this.quantity += quantity;
			System.out.printf("%d itens adicionado no estoque %n",quantity);
		}
		else {
			System.out.println("Quantidade invalida");
		}
	}
	
	public void removerEstoque(int quantity) throws EstoqueInsuficienteException {
		if (quantity > 0 && quantity <= this.quantity) {
			this.quantity -= quantity;
		}
		else {
			throw new EstoqueInsuficienteException("Estoque insuficiente!");
		}
	}
	
	
}
