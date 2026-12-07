package Etapa1;
//Autor Bernardo de Sousa Franco
// Função:calcular e imprimir o valor de uma função
import java.util.Scanner;
public class C05EX01 {
    public static void main(String[] args) {
        double x, fx;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe o valor de X na expressão: f(x) = x³ + 4x + 10 : ");
        x = teclado.nextDouble();
        fx = Math.pow(x,3) + 4 * x + 10;
        System.out.println("Resultado: f("+x+") = "+x+"³ + 4 * "+x+" + 10 = "+fx);




    }
}
