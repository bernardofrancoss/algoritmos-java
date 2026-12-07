//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EXTRA3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        final int LIMITE = 50;
        String[] nomes = new String[LIMITE];
        double[] impostos = new double[LIMITE];

        int totalFuncionarios = 0;
        String nomeInformado;


        System.out.println("--- Cadastro de Funcionários (Digite 'FIM' para terminar) ---");

        System.out.print("Informe o nome do funcionário: ");
        nomeInformado = teclado.nextLine().trim();

        while (!nomeInformado.equalsIgnoreCase("FIM") && totalFuncionarios < LIMITE) {
            nomes[totalFuncionarios] = nomeInformado;

            System.out.print("Informe o salário bruto: R$ ");
            double salario = teclado.nextDouble();

            System.out.print("Informe a quantidade de dependentes: ");
            int dependentes = teclado.nextInt();
            teclado.nextLine();


            impostos[totalFuncionarios] = C13EXTRA2.calcularIRPF(salario, dependentes);

            totalFuncionarios++;

            System.out.print("\nInforme o nome do próximo funcionário: ");
            nomeInformado = teclado.nextLine().trim();
        }


        for (int i = 0; i < totalFuncionarios - 1; i++) {
            for (int j = 0; j < totalFuncionarios - 1 - i; j++) {


                if (nomes[j].compareToIgnoreCase(nomes[j + 1]) > 0) {


                    String auxNome = nomes[j];
                    nomes[j] = nomes[j + 1];
                    nomes[j + 1] = auxNome;


                    double auxImposto = impostos[j];
                    impostos[j] = impostos[j + 1];
                    impostos[j + 1] = auxImposto;
                }
            }
        }


        System.out.println("\n--- Relatório de Impostos (Ordem Alfabética) ---");
        for (int aux = 0; aux < totalFuncionarios; aux++) {
            System.out.print("Funcionário: " + nomes[aux]);

            if (impostos[aux] == 0) {
                System.out.println(" -> Imposto = Isento");
            } else {
                System.out.printf(" -> Imposto = R$ %.2f\n", impostos[aux]);
            }
        }

        teclado.close();
    }
}