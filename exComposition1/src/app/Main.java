package app;

public class Main {

	public static void main(String[] args) {
		
		Processador processadorP1 = new Processador("Ryzen7000", 30);
		Computador p1 = new Computador("Gamer",processadorP1);
		
		processadorP1.info();
		p1.infoPc();
		
		
		

	}

}
