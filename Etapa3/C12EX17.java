//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numero = new int[10];
        int cont = 0;
        double soma = 0, media;
        for (int aux = 0; aux < numero.length; aux++) {
            System.out.println("Informe um número inteiro: ");
            numero[aux] = teclado.nextInt();
        }
        System.out.println("Os números pares são: ");
        for (int aux = 0; aux < numero.length; aux++) {
            if (numero[aux] % 2 == 0) {
                soma += numero[aux];
                cont++;
                System.out.print(numero[aux]+" ");

            }
        }
        media = soma / cont;
        System.out.print("A media dos números pares é = "+media);
        teclado.close();

    }
}
