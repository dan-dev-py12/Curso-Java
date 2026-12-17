package entities;

public class Funcionario {

	private String nome;
	private double salario;
	private int matricula;
	
	public Funcionario(String nome, double salario, int matricula) {
		if (nome == null || nome.equalsIgnoreCase("")) {
			throw new IllegalArgumentException("Dados invalidos [Nome]");
		}
		else if (salario <= 0) {
			throw new IllegalArgumentException("Dados invalidos [Salario");
		}
		else if (matricula < 0) {
			throw new IllegalArgumentException("Dados invalidos [Matricula]");
		}
		this.nome = nome;
		this.salario = salario;
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	
	
}
/*
3. Matrícula não pode ser negativa.
4. Não pode existir matrícula duplicada.*/