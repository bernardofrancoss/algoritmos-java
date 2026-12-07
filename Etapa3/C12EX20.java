//Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];
        int cont = 0;
        double soma = 0;
        for (int aux = 0; aux < numeros.length; aux++){
            System.out.println("Informe um número inteiro: ");
            numeros[aux] = teclado.nextInt();
        }
        System.out.println("Os números que são maiores que o ultimo número informado são: ");
        for (int aux = 0; aux < numeros.length; aux++){
            if (numeros[aux] > numeros[9]){
                cont++;
                soma+=numeros[aux];
                System.out.print(numeros[aux]+"\n ");

            }
        }
        System.out.println("A media dos números números maiores que o ultimo é: "+soma / cont);
        teclado.close();
    }
}
