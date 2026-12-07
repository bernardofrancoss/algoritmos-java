//Bernardo de Sousa Franco
//Função:
package Etapa2;

import java.util.Scanner;

public class C08EX06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero, somaD4 = 0, cont1 = 0;

        for (int aux = 1; aux <= 10; aux++) {
            System.out.println("Informe um número inteiro: ");
            numero = teclado.nextInt();

            if (numero % 2 == 0) {
                System.out.println(" O número " + numero + " é par.");

            } else System.out.println("O número é impar");

            if (numero % 4 == 0) {
                somaD4 += numero;
            }
            if (numero % 3 == 0) cont1++;


        }
        System.out.println("A soma dos número dividos por 4 é = " + somaD4);
        System.out.println("A quantide de números diviseis por 3 é: " + cont1);
        teclado.close();

    }

}
