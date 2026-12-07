package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX06 {
    public static void main(String[] args) {
        double a, b, c, xo, yo, distancia;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o valor de A: ");
        a = teclado.nextDouble();
        System.out.println("Informe o valor de B: ");
        b = teclado.nextDouble();
        System.out.println("Informe o valor de C: ");
        c = teclado.nextDouble();

        do {
            System.out.println("Informe o valor de Xo: ");
            xo = teclado.nextDouble();
            System.out.println("Informe o valor de Yo: ");
            yo = teclado.nextDouble();

            distancia = (a * xo + b * yo + c) / Math.sqrt(a * a + b * b);

            if (distancia != 0){
                System.out.println("Distancia = "+distancia);}

        } while (distancia != 0);

        System.out.println("Ponto coincidente encontrado: Xo="+xo+" Yo="+yo);

        teclado.close();
    }
}