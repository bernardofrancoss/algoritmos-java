//Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];
        double numReal;
        for (int aux = 0; aux < numeros.length; aux++) {
            System.out.println("Informe um número inteiro: ");
            numeros[aux] = teclado.nextInt();

        }
        System.out.println("Informe um número real ");
        numReal = teclado.nextDouble();

        System.out.println("O resultado das multiplicações dos número reais é: ");

        for (int aux = 0; aux < numeros.length; aux++){
            System.out.println(numeros[aux] * numReal);
        }
        teclado.close();
    }
}
