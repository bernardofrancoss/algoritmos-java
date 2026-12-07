package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX01 {
    public static void main(String[] args) {
        double valorFinan, multa, media;
        int cont = 0, soma = 0;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println("Informe o valor Financeiro: ");
            valorFinan = teclado.nextDouble();
            if (valorFinan != -1) {
                cont++;
                multa = 0.10 * valorFinan;
                soma += multa;
                System.out.println("O valor da multa é: " + multa);
            }


        } while (valorFinan != -1);
        media = (float) soma / cont;
        System.out.println("A media das multas é = " + media);
        teclado.close();
    }
}
