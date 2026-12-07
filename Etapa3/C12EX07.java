//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX07 {
    public static void main() {
        Scanner teclado = new Scanner(System.in);
        String nomes[] = new String[50];
        int notas[] = new int[50];

        for (int aux = 0; aux < nomes.length; aux++) {
            System.out.print("Informe o nome do aluno: ");
            nomes[aux] = teclado.nextLine();
            System.out.print("Informe a nota do aluno: ");
            notas[aux] = teclado.nextInt();
            System.out.println(" ");
            teclado.nextLine();
        }
        for (int aux = 0; aux < notas.length; aux++) {
            if (notas[aux] <= 30) {
                System.out.println("O aluno " + nomes[aux] + " teve conceito D");
            } else if (notas[aux] <= 60) {
                System.out.println("O aluno " + nomes[aux] + " teve conceito C");
            } else if (notas[aux] <= 80) {
                System.out.println("O aluno " + nomes[aux] + " teve conceito B");
            }else {
                System.out.println("O aluno " + nomes[aux] + " teve conceito A");
            }


        }
        teclado.close();
    }
}



