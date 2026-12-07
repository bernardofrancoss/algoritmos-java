package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX30 {
    public static void main(String[] args) {
        double x, s;
        int n;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o valor de x: ");
        x = teclado.nextDouble();
        System.out.println("Informe o valor de n: ");
        n = teclado.nextInt();

        s = Math.log(x);

        for (int aux = 1; aux <= n; aux++){
            s += Math.pow(x, aux) / aux;
        }

        System.out.println("S = "+s);

        teclado.close();
    }
}