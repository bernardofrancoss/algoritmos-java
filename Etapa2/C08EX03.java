package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX03 {
    public static void main(String[] args) {
        long notaFinal, falta;
        int aprovados = 0, reprovados;
        Scanner teclado = new Scanner(System.in);
        for (int repeticao = 1; repeticao <= 50; repeticao++) {
            System.out.println("Digite a nota final do Aluno: ");
            notaFinal = teclado.nextLong();
            if (notaFinal == -1)
                break;
            System.out.println("Digite o número de  faltas do aluno: ");
            falta = teclado.nextLong();
            if (notaFinal >= 65 && falta <= 16) {
                System.out.println("ALUNO APROVADO");
                aprovados++;
            } else System.out.println("REPROVADO");
        }

        reprovados = 3 - aprovados;
        System.out.println("Número de Alunos APROVADOS: " + aprovados +
                "\nNúmero de Alunos REPROVADOS: " + reprovados);
        teclado.close();


    }
}


