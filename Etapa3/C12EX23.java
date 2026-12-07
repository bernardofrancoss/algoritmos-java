//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX23 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] vet1 = new int[10];
        int[] vet2 = new int[10];
        int cont = 0;

        for (int aux = 0; aux < vet1.length; aux++) {
            System.out.println("Informe um número inteiro: ");
            vet1[aux] = teclado.nextInt();
        }
        for (int aux = 0; aux < vet1.length; aux++){
            if (vet1[aux] % 3 == 0){
                vet2[cont] = vet1[aux];
                cont++;
            }
        }
        System.out.println("Os números impares passados para o vetor 2 são:");
        for (int aux = 0; aux < vet1.length; aux++){
            System.out.print(vet2[aux]+" ");
        }


    }
}
