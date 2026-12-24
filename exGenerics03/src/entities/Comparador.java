package entities;


public class Comparador<T extends Comparable<T>> {

 public T maior(T valor1, T valor2) {
     if (valor1.compareTo(valor2) >= 0) {
         return valor1;
     }
     return valor2;
 }
}