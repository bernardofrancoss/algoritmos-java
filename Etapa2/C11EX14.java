package Etapa2;
// Bernardo de Sousa Franco
import java.util.Scanner;

public class C11EX14 {
    public static void main(String[] args) {
        double pi = 0, soma = 0, sinal = 1;
        int cont = 0, denominador = 0;

        cont = 1;
        denominador = 1;

        while (pi < 3.1416 || pi > 3.1417) {
            soma += sinal * (1.0 / denominador);
            pi = 4 * soma;
            sinal = sinal * -1;
            denominador += 2;
            cont++;
        }

        System.out.println("Valor de PI = " + pi);
        System.out.println("Termos = " + cont);
    }
}