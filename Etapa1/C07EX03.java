//Autor: Bernardo de Sousa Franco
//Função: Calcular multa por atraso (C07ex03).
package Etapa1;
import java.util.Scanner;
public class C07EX03 {
    public static void main(String[] args) {
        double imposto, multa;
        int dias;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Imposto:");
        imposto = teclado.nextDouble();
        System.out.println("Dias:");
        dias = teclado.nextInt();
        switch (dias) {
            case 0: case 1: case 2: case 3: case 4: case 5:
                multa = 0;
                break;
            case 6: case 7: case 8:
                multa = imposto * 0.02;
                break;
            case 9: case 10:
                multa = (imposto * 0.10) + (dias * 0.005 * imposto);
                break;
            default:
                multa = (imposto * 1.50) + (dias * 1.00);
                break;
        }
        System.out.printf("Multa = R$ %.2f\n", multa);
        teclado.close();
    }
}
