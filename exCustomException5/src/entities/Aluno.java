package entities;



public class Aluno {

	
	private String nome;
	private int numMatricula;
	private String curso;

	
	public Aluno(String nome, int numMatricula, String curso) {
		this.nome = nome;
		this.numMatricula = numMatricula;
		this.curso = curso;
	}


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getNumMatricula() {
		return numMatricula;
	}

	public void setNumMatricula(int numMatricula) {
		this.numMatricula = numMatricula;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}
	
	public void cadastraAluno(Aluno aluno) {
		
	}
	
}
