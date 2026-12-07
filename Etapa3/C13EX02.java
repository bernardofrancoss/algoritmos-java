//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double valorX, fdx;
        do {
            System.out.println("\nInforme o valor de X (-1 para encerrar): ");
            valorX = teclado.nextDouble();
            if (valorX != -1){
                fdx = C13EX02funcao.funcao(valorX);
                System.out.println("O resultado da função é: "+fdx);

            }
        }while (valorX != -1);
        System.out.println("Programa encerrado.");
        teclado.close();

    }
}
