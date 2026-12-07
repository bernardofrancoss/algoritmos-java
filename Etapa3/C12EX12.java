//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome[] = new String[8];
        int nota[] = new int[8], notaMaior = -1;
        for (int aux = 0; aux < nota.length; aux++) {
            System.out.print("Informe o nome do aluno: ");
            nome[aux] = teclado.nextLine();
            System.out.print("Informe a nota do aluno: ");
            nota[aux] = teclado.nextInt();
            teclado.nextLine();
            System.out.println(" ");
        }
        for (int aux = 0; aux < nota.length; aux++){
            if (nota[aux] >= notaMaior){
                notaMaior = nota[aux];

            }
        }
        for (int aux = 0; aux < nota.length; aux++){
            if (nota[aux] == notaMaior){
                System.out.println("Os alunos obtiveram a maior nota foram: " +
                        "\n"+nome[aux]);
            }
        }
        teclado.close();

    }
}
