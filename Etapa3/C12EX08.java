//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero[] = new int[20];
        for (int aux = 0; aux < numero.length; aux++) {
            System.out.println("Informe um número inteiro: ");
            numero[aux] = teclado.nextInt();
        }
        for (int aux = 0; aux < 10; aux++) {
            System.out.print(numero[aux] + numero[aux] + 10 + " ");
        }
        teclado.close();

    }
}
