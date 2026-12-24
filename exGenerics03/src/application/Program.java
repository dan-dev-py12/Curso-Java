package application;

import entities.Comparador;


public class Program {
 public static void main(String[] args) {
     

	 Comparador<Integer> inteiros = new Comparador<>();
     System.out.println(inteiros.maior(10, 25));

     Comparador<Double> decimais = new Comparador<>();
     System.out.println(decimais.maior(7.8, 3.2)); 

     Comparador<String> textos = new Comparador<>();
     System.out.println(textos.maior("banana", "abacaxi")); 
 
 
 
 }

}