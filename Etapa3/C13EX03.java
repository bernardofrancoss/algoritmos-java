//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero, posicao, digitoResultante;

        System.out.println("Informe o número inteiro (de 0 até 999999999): ");
        numero = teclado.nextInt();

        System.out.println("Informe a posição do dígito (de trás para frente): ");
        posicao = teclado.nextInt();


        digitoResultante = metodo(numero, posicao);

        System.out.println("Retorno = " + digitoResultante);

        teclado.close();
    }


    static int metodo(int numero, int posicao) {
        for (int aux = 1; aux < posicao; aux++) {
            numero = numero / 10;
        }
        return numero % 10;
    }
}