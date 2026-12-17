package entities;


import java.util.ArrayList;
import java.util.List;

import exception.MatriculaDuplicadaException;

public class CadastraAluno {

	

    private List<Aluno> alunos = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) throws MatriculaDuplicadaException {
    	int novaMatricula = aluno.getNumMatricula();
        for (Aluno estudante : alunos) {
        	if(estudante.getNumMatricula() == novaMatricula) {
        		throw new MatriculaDuplicadaException("Matricula Duplicada!");
        	}			
        }
        System.out.printf("Aluno: %s cadastrado%n",aluno.getNome());
		alunos.add(aluno);

    }

}