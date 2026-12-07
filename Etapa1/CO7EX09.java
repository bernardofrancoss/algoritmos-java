package Etapa1;
//Bernardo de Sousa Franco
//Função: Calcular o valor do boleto da academia
import java.util.Scanner;
public class CO7EX09 {
    public static void main(String[] args) {
        int plano, aulasExtras, meses;
        double mensalidade = 0, valorAulas, total;
        boolean universitario;
        Scanner teclado = new Scanner(System.in);

        // ENTRADA DE DADOS:
        System.out.print("Informe o plano (1, 2 ou 3): ");
        plano = teclado.nextInt();

        System.out.print("Informe a quantidade de aulas extras: ");
        aulasExtras = teclado.nextInt();

        System.out.print("Informe o tempo de matrícula em meses: ");
        meses = teclado.nextInt();

        System.out.print("É estudante universitário? (S/N): ");
        universitario = teclado.next().equalsIgnoreCase("s");

        // CÁLCULO:
        switch (plano) {
            case 1 -> mensalidade = 80;
            case 2 -> mensalidade = 130;
            case 3 -> mensalidade = 200;
            default -> mensalidade = 0;
        }

        if (aulasExtras <= 5) {
            valorAulas = aulasExtras * 15;
        } else if (aulasExtras <= 15) {
            valorAulas = aulasExtras * 12;
        } else {
            valorAulas = aulasExtras * 10;
        }

        total = mensalidade + valorAulas;

        if (meses > 12) {
            total = total - (total * 0.10);
        }

        if (universitario) {
            total = total - (total * 0.05);
        }

        // SAÍDA DE DADOS:
        System.out.printf("Total a pagar: R$%.2f", total);

        teclado.close();
    }
}