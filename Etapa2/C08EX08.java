package Etapa2;
//Autor:Bernardo de Sousa Franco
import java.util.Scanner;
//Função: Ler a nota final e o total de faltas de todos os 50 alunos de uma disciplina.
public class C08EX08 {
    public static void main(String[] args) {
        int nota, falta, mediaAprovados, soma = 0, contAprovados = 0, cont1 = 0;
        Scanner teclado = new Scanner(System.in);

        for (int aux = 1; aux <= 50; aux++) {


            System.out.println("Informe sua nota: ");
            nota = teclado.nextInt();

            System.out.println("Informe a quantidade de Faltas: ");
            falta = teclado.nextInt();

            //Alunos Aprovados entram nessse IF.

            if (nota >= 65 & falta <= 16) {
                System.out.println("Nota = " + nota + " e Falta = " + falta + " = ALUNO APROVADO");
                contAprovados++;
                soma += nota;

                //Alunos reprovados entram nesse Else.

            } else {
                System.out.println("Nota = " + nota + " e Falta = " + falta + " = ALUNO REPROVADO");

                //Alunos com mais de 16 faltas entram neste IF.

            }
            if (falta > 16) {
                cont1++;
            }


        }//A media dos alunos que foram reprovados sendo impressa.

        mediaAprovados = soma / contAprovados;
        System.out.println("\nMédia das notas dos aprovados = " + mediaAprovados + "\nQuantidade de alunos com mais de 16 faltas: " + cont1);

    }
}
