//autor: Bernardo de Sousa Franco
package Etapa3;

import java.util.Scanner;

public class C12EX03 {
    public static void main(String[] args) {
        int vet[] = new int[10];
        Scanner teclado = new Scanner(System.in);
        for (int aux = 0; aux < vet.length; aux++) {
            System.out.print("Informe um número inteiro: ");
            vet[aux] = teclado.nextInt();
        }
        for (int aux = 0; aux < vet.length; aux++) {
                System.out.print(Math.pow(vet[aux],2)+" ");

        }
        teclado.close();

    }
}