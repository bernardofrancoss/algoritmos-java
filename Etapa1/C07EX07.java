//Bernardo de Sousa Franco
//Função: Calcular o valor de X.
package Etapa1;
import java.util.Scanner;
public class C07EX07 {
    public static void main(String[] args) {
        double fx, x;
        Scanner teclado = new Scanner(System.in);
        //ENTRADA DE DADOS:
        System.out.println("Informe o valor de X: ");
        x = teclado.nextDouble();
        //SAÍDA DE DADOS:
        fx = (2 * Math.pow(x,3) + 5)/Math.sqrt(x + 3) + Math.pow(x,2.0/5);
        System.out.printf("O valor de FX é = %.4f ",fx);
        teclado.close();

    }
}
