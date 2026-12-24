package entities;

public class Analisador<T extends Comparable<T>> {

	public T maior(T valor1, T valor2, T valor3) {
	    T resultado = valor1;
	    if (valor2.compareTo(resultado) > 0) {
	        resultado = valor2;
	    }
	    if (valor3.compareTo(resultado) > 0) {
	        resultado = valor3;
	    }
	    return resultado;
	}
	public T menor(T valor1, T valor2, T valor3) {
	    T resultado = valor1;
	    if (valor2.compareTo(resultado) < 0) {
	        resultado = valor2;
	    }
	    if (valor3.compareTo(resultado) < 0) {
	        resultado = valor3;
	    }
	    return resultado;
	}


}
