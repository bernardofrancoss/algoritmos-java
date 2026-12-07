//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX01 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int x1, x2, y1, y2;

        System.out.println("Informe o valor de X1: ");
        x1 = teclado.nextInt();
        System.out.println("Informe o valor de Y1: ");
        y1 = teclado.nextInt();
        System.out.println("Informe o valor de X2: ");
        x2 = teclado.nextInt();
        System.out.println("Informe o valor de Y2: ");
        y2 = teclado.nextInt();


        double resultado = distancia(x1, x2, y1, y2);


        System.out.printf("A distância entre os pontos é: %.4f\n", resultado);

        teclado.close();
    }

    static double distancia(int x1, int x2, int y1, int y2) {

        double distancia = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
        return distancia;
    }
}