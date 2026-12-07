//Autor: Bernardo de Sousa Franco
//Função: Calcular conta de TV a cabo (C06ex15).
package Etapa1;
import java.util.Scanner;
public class C06EX15 {
    public static void main(String[] args) {
        int pacote, dias;
        double extras, fixo=0, ppp=0, total;
        String cidade;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Pacote:");
        pacote = teclado.nextInt();
        System.out.println("Dias:");
        dias = teclado.nextInt();
        System.out.println("Extras:");
        extras = teclado.nextDouble();
        teclado.nextLine();
        System.out.println("Cidade:");
        cidade = teclado.nextLine().trim();
        if (pacote == 1) {
            fixo = 65.00;
            ppp = (dias * 1.20 > 65.00) ? 65.00 : dias * 1.20;
        } else if (pacote == 2) {
            fixo = 104.00;
            ppp = dias * 2.10;
        } else if (pacote == 3) {
            fixo = 137.00;
            ppp = 0;
        }
        total = fixo + ppp + extras;
        if (cidade.equalsIgnoreCase("Belo Horizonte") || cidade.equalsIgnoreCase("BH")) {
            total = total * 1.0;
        } else if (cidade.equalsIgnoreCase("São Paulo") || cidade.equalsIgnoreCase("SP")) {
            total = total * 1.01;
        } else if (cidade.equalsIgnoreCase("Rio de Janeiro") || cidade.equalsIgnoreCase("RJ")) {
            total = total * 1.015;
        } else {
            total = total * 1.02;
        }
        System.out.printf("Valor da conta = R$%.2f\n", total);
        teclado.close();
    }
}