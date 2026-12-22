package application;

public class TadNum {
	private double valor;
	
	public TadNum() {
		this.valor = 0;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		if (valor < 0) {
			this.valor = 0;
			msg("valor menor que 0 -> corrigido para 0");
		}else if (valor > 40 && valor < 60) {
			if (valor < 50) {
				valor = 40;
				msg("valor no intervalo nao suportado -> corrido para 40");
			} else {
				valor = 60;
				msg("valor no intervalo nao suportado -> corrigido para 60");
			}
		} else if (valor > 100) {
			valor = 100;
			msg("valor maior que 100 -> corrigido para 100");
		}
		this.valor = valor;
		System.out.println("Novo valor atribuido.");
	}
	
	private void msg(String txt) {
		System.out.println("\n\n!!! NOTA: "+ txt  + "!!!\n\n");
	}
	
	
}
