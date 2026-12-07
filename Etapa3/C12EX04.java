//autor: Bernardo de Sousa Franco
package Etapa3;

import java.util.Scanner;

public class C12EX04 {
    public static void main(String[] args) {
        int vet[] = new int[20];
        Scanner teclado = new Scanner(System.in);
        for (int aux = 0; aux < vet.length; aux++) {
            System.out.print("Informe o número do corredor : ");
            vet[aux] = teclado.nextInt();
        }
        for (int aux = 0; aux < 10 ; aux++) {
                System.out.print(vet[aux]+"/"+vet[aux + 10]+" ");

        }

    }
}