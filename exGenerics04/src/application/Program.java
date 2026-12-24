package application;

import entities.Analisador;


public class Program {
 public static void main(String[] args) {

	 Analisador<Integer> inteiros = new Analisador<>();
	 System.out.println(inteiros.maior(15, 42, 8));
	 System.out.println(inteiros.menor(15, 42, 8));
	 
	 Analisador<Double> decimais = new Analisador<>();
	 System.out.println(decimais.maior(9.5, 2.3, 7.1));
	 System.out.println(decimais.menor(9.5, 2.3, 7.1));
	 
	 Analisador<String> textos = new Analisador<>();
	 System.out.println(textos.maior("pera", "uva", "maca"));
	 System.out.println(textos.menor("pera", "uva", "maca"));

 }

}
