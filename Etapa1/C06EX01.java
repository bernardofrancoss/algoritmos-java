//Autor: Bernardo de Sousa Franco
//Função: Calcular o valor de FX
package Etapa1;
import java.util.Scanner;
public class C06EX01 {
    public static void main(String[] args) {
        double fx, x;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor de X:");
        x = teclado.nextDouble();
        if (x <= 4) {
            fx = (5.0 * x + 3.0) / Math.sqrt(16 - Math.pow(x, 2));
        } else
            if (x == 4) {
                fx = 0;
            } else // X => 4
                fx = (5.0 * x + 3.0 / Math.sqrt(Math.pow(x,2) - 16));
        System.out.println("Resultado FX: FX = "+fx);
        teclado.close();
    }
}
