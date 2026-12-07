//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] nomes = new String[5];
        String nome;
        int pos = -1;
        for (int aux = 0; aux < nomes.length; aux++) {
            System.out.println("Informe o nome das pessoas que estão na fila: ");
            nomes[aux] = teclado.nextLine();
        }
        System.out.println("Informe o nome da pessoa para descobrir sua posição na fila: ");
        nome = teclado.nextLine();
        for (int aux = 0; aux < nomes.length; aux++) {
            if (nome.equalsIgnoreCase(nomes[aux])) {
                pos = aux;
            }

        }
        if (pos == -1) {
            System.out.println("A pessoa infomada não se encontra na fila.");
        } else {
            System.out.println("A pessoa informada se encontra na posição: " + pos);
        }
        teclado.close();

    }
}
