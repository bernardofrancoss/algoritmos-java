//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] bilhetes = new int[100];
        int sorteado;
        int pos = -1;

        for (int aux = 0; aux < bilhetes.length; aux++) {
            System.out.println("Informe o número do bilhete de loteria comprado: ");
            bilhetes[aux] = teclado.nextInt();
        }

        System.out.println("Informe o número do bilhete sorteado no primeiro prêmio: ");
        sorteado = teclado.nextInt();

        for (int aux = 0; aux < bilhetes.length; aux++) {
            if (sorteado == bilhetes[aux]) {
                pos = aux;
            }
        }

        if (pos == -1) {
            System.out.println("A pessoa não foi premiada.");
        } else {
            System.out.println("A pessoa foi premiada!");
        }

        teclado.close();
    }
}