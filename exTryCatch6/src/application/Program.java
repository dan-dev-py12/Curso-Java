package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Produto;

public class Program {

	


	public static void main(String[] args) {
		
		List<Produto> produtos = new ArrayList<>();
		
		try(Scanner sc = new Scanner(System.in)){
			System.out.print("Nome do produto: ");
			String nome = sc.nextLine();
			
			System.out.print("Preco: ");
			double preco = Double.parseDouble(sc.nextLine());
			
			System.out.print("Quantidade: ");
			int quantidade = Integer.parseInt(sc.nextLine());
			
			if (preco >=0 && quantidade >= 0) {
				double estoque = preco * quantidade;
				Produto prod = new Produto(nome,preco,quantidade);
				produtos.add(prod);
				System.out.println("Produto cadastrado!");
				System.out.println("------------------------------------------");
				System.out.printf("Nome: %s%n",prod.getNome());
				System.out.printf("Preco: %.2f%n",prod.getPreco());
				System.out.printf("Quantidade: %d%n",prod.getQuantidade());
				
				System.out.printf("Valor total em estoque: %.2f%n ",estoque);
			}else {
				System.out.println("Preco ou quantidade invalidos");
			}
			
			
			
			
		}
		catch (NumberFormatException e) {
			System.out.println("Dados invalidos!");
			System.out.println("Tente novamente!");
		}
		finally {
			System.out.println("Operacao finalizada!");
		}
		
		
		
	}

}
/*2. Consulta de produtos
Fácil
Crie uma classe Produto com:
- String nome
- double preco
- int quantidade
No programa principal, solicite os dados de um produto.

Requisitos:
- Utilize Double.parseDouble() para o preço.
- Utilize Integer.parseInt() para a quantidade.
- Trate entradas inválidas.
- Não permita preço negativo ou quantidade negativa.
- Exiba o valor total em estoque (preço × quantidade).*/