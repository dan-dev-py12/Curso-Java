package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import entities.Produto;
import exception.EstoqueInsuficienteException;

public class Program {

	public static void main(String[] args) {
		
		List<Produto> produtos = new ArrayList<>();
		
		try(Scanner sc = new Scanner(System.in)){
			while (true) {
				try {
					System.out.printf("1-Novo produto%n"
							+ "2-Adicionar estoque%n"
							+ "3-Remover estoque%n"
							+ "4-Listar produtos%n"
							+ "5-Sair%n");
					int op = sc.nextInt();
					if (op == 1) {
						System.out.println("Nome do produto: ");
						String nome = sc.next();
						
						System.out.println("Preco do produto: ");
						double preco = Double.parseDouble(sc.next());
						
						System.out.println("Quantidade em estoque: ");
						int quantidade = sc.nextInt();
						
						if (preco > 0 && quantidade > 0) {
							Produto produto = new Produto(nome,preco,quantidade);
							produtos.add(produto);
							
							System.out.println("Produto cadastrado: " + nome);
						}
						else {
							System.out.println("Quantidade e/ou preco invalidos!");
							System.out.println("Tente novamente!");
							continue;
						}
						
					}
					else if (op == 2) {
						System.out.println("Qual o indice do produto que vc quer mudar o estoque? ");
						int indice = sc.nextInt();
						
						System.out.println("Quantos itens vc quer adicionar? ");
						int itens = sc.nextInt();
						
						if (indice < 0 || indice >= produtos.size()) {
						    System.out.println("Indice invalido");
						    continue;
						}
						
						produtos.get(indice).adicionarEstoque(itens);
					}
					else if (op == 3) {
						System.out.println("Qual o indice do produto que vc quer remover estoque? ");
						int indice = sc.nextInt();
						
						System.out.println("Quantos itens vc quer remover? ");
						int itens = sc.nextInt();
						
						if (indice < 0 || indice >= produtos.size()) {
						    System.out.println("Indice invalido");
						    continue;
						}
						
						produtos.get(indice).removerEstoque(itens);
					}
					else if (op == 4) {
						for (Produto produto : produtos) {
							System.out.println("Nome do produto: "+produto.getName());
							System.out.println("Preco: "+produto.getPrice());
							System.out.println("Quantidade: "+produto.getQuantity());
							System.out.println("-----------------------------------------");
						}
						
					}
					else if (op == 5) {break;}
				}
				
				catch(EstoqueInsuficienteException e) {
					System.out.println(e.getMessage());
				}
				catch(InputMismatchException e) {
					System.out.println("Entrada de dado invalido");
					break;
				}
				catch(NumberFormatException e) {
					System.out.println("Erro: "+e.getMessage());
					break;
				}

			}
		}
		finally {
			System.out.println("Programa encerado!");
		}
	}

}
