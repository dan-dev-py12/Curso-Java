package application;



import entities.Aluno;
import exception.NotaInvalidaException;

public class Program {

	public static void main(String[] args) {

		try{
			Aluno aluno = new Aluno("Daniel");
			aluno.adicionarNota(9.5);
			aluno.adicionarNota(8.5);
			aluno.adicionarNota(7.0);
			aluno.adicionarNota(6.8);
			
			System.out.println("Media: "+ aluno.calcularMedia(aluno.getNotas()));
		}
		catch(NotaInvalidaException e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}