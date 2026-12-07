//Autor: Bernardo de Sousa Franco
package Etapa3;

import java.util.Scanner;

public class C12EX09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero[] = new int[10];
        double soma = 0;
        for (int aux = 0; aux < numero.length; aux++){
            System.out.print("Informe um número inteiro: ");
            numero[aux] = teclado.nextInt();
            soma += numero[aux];
        }
        for (int aux = 0; aux < numero.length; aux++){
            if (soma % numero[aux] == 0){
                System.out.print(numero[aux]+" ");

            }

        }
        teclado.close();
    }
}
