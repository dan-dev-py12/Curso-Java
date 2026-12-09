package exComposition4;

public class Main {

	public static void main(String[] args) {
		
		Motor M1 = new Motor("Ciclo Otto",1000);
		Proprietario P1 = new Proprietario("Daniel",18);
		Carro C1 = new Carro("Civic",M1,P1);
		
		Motor M2 = new Motor("Ciclo Diesel",3000);
		Proprietario P2 = new Proprietario("Marcos",33);
		Carro C2 = new Carro("4X4",M2,P2);
		
		C1.exibirCarro();
		System.out.println("--------------------------------------");
		C2.exibirCarro();
		
		
		
		

	}

}
