package Etapa2;
//Autor: Bernardo de Sousa Franco

import java.util.Scanner;

public class C08EX29 {
    public static void main(String[] args) {
        int nY, nX;
        double resultado = 1;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o valor de X:");
        nX = teclado.nextInt();

        System.out.println("Informe o valor de Y:");
        nY = teclado.nextInt();

        System.out.println("____________________________EXPONENCIAÇÃO_____________________________________________");

        for (int aux = 1; aux <= nY; aux++) {

            resultado *= nX;

            System.out.println(resultado);


        }
        System.out.println("____________________________RESULTADO_____________________________________________");

        System.out.println(" O resultado de " + nX + " elevado a " + nY + " é: " + resultado);

        teclado.close();


    }
}