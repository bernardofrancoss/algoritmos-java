package Etapa2;

import java.util.Scanner;

public class C11EX10{

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double altura, peso;
        char sexo;
        String sexoStr;

        int contPessoas = 0, contMulheres = 0, contMulheresPesoMenor60 = 0, contHomens = 0;
        double somaAlturaHomens = 0;

        System.out.println("=== Estudo Estatístico de Funcionários ===");
        System.out.println("(Digite 0 na altura para encerrar)\n");

        do {
            System.out.print("Informe a altura (em metros): ");
            altura = teclado.nextDouble();
            teclado.nextLine();

            if (altura == 0) {
                System.out.println("\nEncerramento do cadastro.");
                break;
            }

            System.out.print("Informe o peso (em kg): ");
            peso = teclado.nextDouble();
            teclado.nextLine();

            do {
                System.out.print("Informe o sexo (M/F): ");
                sexoStr = teclado.nextLine().trim().toUpperCase();

                if (!sexoStr.equals("M") && !sexoStr.equals("F")) {
                    System.out.println("Sexo inválido! Digite apenas M ou F.");
                }

            } while (!sexoStr.equals("M") && !sexoStr.equals("F"));

            sexo = sexoStr.charAt(0);

            contPessoas++;

            if (sexo == 'F') {
                contMulheres++;
                if (peso < 60) {
                    contMulheresPesoMenor60++;
                }
            } else {
                contHomens++;
                somaAlturaHomens += altura;
            }

            System.out.println("Dados registrados com sucesso!\n");

        } while (altura != 0);

        System.out.println("\n========== RESULTADOS ==========");
        System.out.printf("Quantidade de pessoas pesquisadas : %d%n", contPessoas);
        System.out.printf("Quantidade de mulheres            : %d%n", contMulheres);

        if (contHomens > 0) {
            System.out.printf("Altura média dos homens           : %.3f m%n", somaAlturaHomens / contHomens);
        } else {
            System.out.println("Altura média dos homens           : Nenhum homem cadastrado.");
        }

        System.out.printf("Mulheres com peso inferior a 60kg : %d%n", contMulheresPesoMenor60);

        teclado.close();
    }
}