//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX04 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeroAleatorio, chute, tentativas = 0;


        numeroAleatorio = (int) Math.floor(Math.random() * 101);

        System.out.println("=== JOGO DA ADIVINHAÇÃO ===");
        System.out.println("O computador gerou um número entre 0 e 100. Tente adivinhar!");


        do {
            System.out.print("\nInforme o seu palpite: ");
            chute = teclado.nextInt();
            tentativas++;

            if (chute > numeroAleatorio) {
                System.out.println("O número gerado é MENOR do que o seu palpite.");
            } else if (chute < numeroAleatorio) {
                System.out.println("O número gerado é MAIOR do que o seu palpite.");
            } else {
                System.out.println("Parabéns! Você acertou o número.");
            }

        } while (chute != numeroAleatorio);


        System.out.println("\nNúmero total de tentativas necessárias: " + tentativas);

        teclado.close();
    }
}