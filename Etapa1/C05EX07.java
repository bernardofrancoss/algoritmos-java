//Autor: Bernardo de Sousa Franco
//Função: Calcular o valor de FX
package Etapa1;
import java.util.Scanner;
public class C05EX07 {
    public static void main(String[] args) {
        double x, fX;
        Scanner tecldo = new Scanner(System.in);
        //ENTRADA DE DADOS:
        System.out.println("Informe o valor de X para a função f(x) = √( (x/4 + 1)² + (1/5)x ): ");
        x = tecldo.nextDouble();
        //SAÍDA DE DADOS:
        fX = Math.sqrt(Math.pow((x/4.0 + 1),2) + 1/5.0 * x);
        System.out.println("resultado: f(x) = √( ("+x+"/4 + 1)² + (1/5)"+x+" = "+fX);
        tecldo.close();

    }
}
