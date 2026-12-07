//Autor:Bernardo de Sousa Franco
//Função calcular a formula de baskara.
package Etapa1;
import java.util.Scanner;
public class C06EX06 {
    public static void main(String[] args) {
        double a, b, c, delta, x, x1, x2;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe o Valor de A: ");
        a = teclado.nextDouble();
        System.out.println("informe o Valor de B: ");
        b = teclado.nextDouble();
        System.out.println("informe o Valor de C: ");
        c = teclado.nextDouble();
        delta = Math.pow(b, 2) - (4 * a * c);
        if (delta < 0) {
            System.out.println("Não existem raízes reais.");
        }
        else if (delta == 0) {
            x = -b / (2 * a);
            System.out.println("Teremos 1 raiz = " + x);
        }
        else {
            x1 = (-b + Math.sqrt(delta)) / (2 * a);
            x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Teremos 2 raízes:");
            System.out.println("Raiz 1 (x1) = " + x1);
            System.out.println("Raiz 2 (x2) = " + x2);
        }

        teclado.close();
    }
}