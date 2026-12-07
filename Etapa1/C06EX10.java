//Autor: Bernardo de Sousa Franco
//Função: Calcular rendimento, IR e valor resgatado de uma aplicação.
package Etapa1;
import java.util.Scanner;
public class C06EX10 {
    public static void main(String[] args) {
        double capital, taxaDiaria;
        int dias;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o capital aplicado:");
        capital = teclado.nextDouble();
        System.out.println("Informe o número de dias:");
        dias = teclado.nextInt();
        System.out.println("Informe a taxa diária (em %):");
        taxaDiaria = teclado.nextDouble();
        System.out.printf("Rendimento = R$%.2f\n", capital * (taxaDiaria / 100) * dias);
        System.out.printf("Imposto de Renda (15%%) = R$%.2f\n", (capital * (taxaDiaria / 100) * dias) * 0.15);
        if (capital > 0) {
            System.out.printf("Valor a ser resgatado = R$%.2f\n",
                    capital + (capital * (taxaDiaria / 100) * dias) - ((capital * (taxaDiaria / 100) * dias) * 0.15) - 10.00);
        } else {
            System.out.println("Capital inválido para resgate.");
        }

        teclado.close();
    }
}
