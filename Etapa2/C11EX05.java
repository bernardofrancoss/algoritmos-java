package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C11EX05 {
    public static void main(String[] args) {
        String nome, nomeMelhor = "";
        double n1, n2, n3, n4, media, mediaGeral, somaMedias = 0, maiorMedia = 0;
        int contAlunos = 0, contAprovados = 0, contExame = 0, contReprovados = 0;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.println("Informe o nome do aluno: ");
            nome = teclado.nextLine();

            if (!nome.equalsIgnoreCase("FIM")) {
                System.out.println("Informe a nota 1: ");
                n1 = teclado.nextDouble();
                System.out.println("Informe a nota 2: ");
                n2 = teclado.nextDouble();
                System.out.println("Informe a nota 3: ");
                n3 = teclado.nextDouble();
                System.out.println("Informe a nota 4: ");
                n4 = teclado.nextDouble();
                teclado.nextLine(); // Limpa buffer

                media = (n1 + n2 + n3 + n4) / 4;
                somaMedias += media;
                contAlunos++;

                if (media >= 7) {
                    contAprovados++;
                } else if (media >= 5) {
                    contExame++;
                } else {
                    contReprovados++;
                }

                if (media > maiorMedia) {
                    maiorMedia = media;
                    nomeMelhor = nome;
                }
            }

        } while (!nome.equalsIgnoreCase("FIM"));

        mediaGeral = somaMedias / contAlunos;

        // Saídas diretas como no seu exemplo
        System.out.println("A média geral da turma é = " + mediaGeral);
        System.out.println("Quantidade de alunos aprovados = " + contAprovados);
        System.out.println("Quantidade de alunos em exame = " + contExame);
        System.out.println("Quantidade de alunos reprovados = " + contReprovados);
        System.out.println("O aluno com a maior média é " + nomeMelhor + " com média " + maiorMedia);

        teclado.close();
    }
}