package main;

public class ExMatriz {
    public class Main {

    public static void main(String[] args) {

        double[][] notas = {
            {8.0, 7.5},
            {6.0, 9.0},
            {5.5, 8.5}
        };

        for (int i = 0; i < notas.length; i++) {

            System.out.println("Aluno " + (i + 1));

            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Nota: " + notas[i][j]);
            }
        }
    }
}
}
