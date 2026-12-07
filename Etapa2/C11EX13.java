package Etapa2;
// Bernardo de Sousa Franco
import java.util.Scanner;

public class C11EX13 {
    public static void main(String[] args) {
        int termos = 0, cont = 0;
        double soma = 0, numerador = 0, denominador = 0, serie = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.print("Informe a quantidade de termos: ");
        termos = teclado.nextInt();

        cont = 1;
        while (cont <= termos) {
            numerador   = cont * Math.pow(9 * cont + 1, 2 * cont);
            denominador = Math.pow(7, cont - 1);
            soma += numerador / denominador;
            cont++;
        }

        serie = 71 + Math.pow(soma, 1.0 / 3.0);

        System.out.println("Valor da Série = " + serie);

        teclado.close();
    }
}