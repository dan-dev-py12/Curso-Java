package entities;

import java.util.ArrayList;

public class Empresa {

	private ArrayList<Funcionario> funcionarios = new ArrayList<>();
	

	
	public void cadastrarFuncionario(Funcionario funcionario) {
		int novaMatricula = funcionario.getMatricula();
		for (Funcionario colaborador : funcionarios) {
			if (colaborador.getMatricula() == novaMatricula) {
				throw new IllegalStateException("Matricula duplicada!");
			}
		}
		funcionarios.add(funcionario);
		System.out.printf("Funcionario %s adc ao cadastro da empresa!%n",funcionario.getNome());
	}
	
	public void listarFuncionarios() {
		if (funcionarios.isEmpty()) {
		    System.out.println("Nenhum funcionario cadastrado.");
		    return;
		}
		System.out.println("---FUNCIONARIOS CADASTRADOS---");
		for (Funcionario funcionario : funcionarios) {
			System.out.println("Nome: "+ funcionario.getNome());
			System.out.println("Salario: "+ funcionario.getSalario());
			System.out.println("Matricula: "+ funcionario.getMatricula());
			System.out.println("------------------------------------------");
		}
		System.out.println("--------------FIM--------------");
	}
}
