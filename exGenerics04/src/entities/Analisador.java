package entities;

public class Analisador<T extends Comparable<T>> {

	public T maior(T valor1, T valor2, T valor3) {
		if (valor1.compareTo(valor2) >= 0) {
			if (valor1.compareTo(valor3) >= 0) {
				return valor1;
			}
		}else if (valor2.compareTo(valor3) > 0){
			return valor2;
		}
		return valor3;
	}
	public T menor(T valor1, T valor2, T valor3) {
		if (valor1.compareTo(valor2) < 0) {
			if (valor1.compareTo(valor3) < 0) {
				return valor1;
			}
		}else if (valor2.compareTo(valor3) < 0){
			return valor2;
		}
		return valor3;
	}


}
