package application;




import entities.Aluno;
import entities.CadastraAluno;
import exception.MatriculaDuplicadaException;

public class Program {

	public static void main(String[] args) {
		
		CadastraAluno cadastro = new CadastraAluno();
		Aluno aluno1 = new Aluno("Daniel Vitor", 1001, "ADS");
		Aluno aluno2 = new Aluno("Maria Eduarda", 1002, "ADS");
		Aluno aluno3 = new Aluno("Joao Pedro", 1003, "Engenharia");
		Aluno aluno4 = new Aluno("Matheus Cavalo", 1004, "Engenharia");
		Aluno aluno5 = new Aluno("Vitor Rock", 1003, "Engenharia");
		
		try {
			cadastro.cadastrarAluno(aluno1);
			cadastro.cadastrarAluno(aluno2);
			cadastro.cadastrarAluno(aluno3);
			cadastro.cadastrarAluno(aluno4);
			cadastro.cadastrarAluno(aluno5);
		}
		catch(MatriculaDuplicadaException e) {
			System.out.println(e.getMessage());
		}
		
		
	}

}
