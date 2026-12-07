//Autor:Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nomeALunos[] = new String[8];
        int notaAlunos[] = new int[8], cont = 0, soma = 0;
        double media;

        for (int aux = 0; aux < nomeALunos.length; aux++){
            System.out.print("Informe o nome do Aluno: ");
            nomeALunos[aux] = teclado.nextLine();
            System.out.print("Informe a nota dos alunos: ");
            notaAlunos[aux] = teclado.nextInt();
            teclado.nextLine();
            System.out.println(" ");
            cont++;
            soma += notaAlunos[aux];

        }
        System.out.println("Os alunos que tiveram as notas acima da média foram: ");
        for (int aux = 0; aux < notaAlunos.length; aux++){
            media = (float) soma / cont;
            if (notaAlunos[aux] >= media){
                System.out.print(nomeALunos[aux]+" ");

            }

        }
        teclado.close();
    }
}
