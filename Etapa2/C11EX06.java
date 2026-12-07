package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C11EX06 {
    public static void main(String[] args) {
        int canal, pessoas, cont4 = 0, cont5 = 0, cont9 = 0, cont12 = 0, totalPessoas = 0;
        double p4, p5, p9, p12;
        Scanner teclado = new Scanner(System.in);

        for (int i = 1; i <= 100; i++) {
            System.out.println("Informe o número do canal (4, 5, 9, 12): ");
            canal = teclado.nextInt();
            System.out.println("Informe o número de pessoas assistindo: ");
            pessoas = teclado.nextInt();

            totalPessoas += pessoas;

            if (canal == 4) {
                cont4 += pessoas;
            }
            if (canal == 5) {
                cont5 += pessoas;
            }
            if (canal == 9) {
                cont9 += pessoas;
            }
            if (canal == 12) {
                cont12 += pessoas;
            }
        }

        p4 = (double) cont4 / totalPessoas * 100;
        p5 = (double) cont5 / totalPessoas * 100;
        p9 = (double) cont9 / totalPessoas * 100;
        p12 = (double) cont12 / totalPessoas * 100;

        System.out.println("Percentual do canal 4 = " + p4 + "%");
        System.out.println("Percentual do canal 5 = " + p5 + "%");
        System.out.println("Percentual do canal 9 = " + p9 + "%");
        System.out.println("Percentual do canal 12 = " + p12 + "%");

        teclado.close();
    }
}