package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX05 {
    public static void main(String[] args) {
        String sexo;
        double altura, peso, somaAlturaH = 0;
        int contGeral = 0, contMulheres = 0, contHomens = 0, contMulherPesoBaixo = 0;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.print("\nInforme o sexo (M/F ou ZZZ para sair): ");
            sexo = teclado.nextLine();

            // Só entra na validação e no processamento se NÃO for ZZZ
            if (!sexo.equalsIgnoreCase("ZZZ")) {


                do {
                    if (!sexo.equalsIgnoreCase("M") && !sexo.equalsIgnoreCase("F")) {
                        System.out.print("Código inválido! Informe novamente (M ou F): ");
                        sexo = teclado.nextLine();
                    }
                } while (!sexo.equalsIgnoreCase("M") && !sexo.equalsIgnoreCase("F"));
                // --- FIM DA VALIDAÇÃO ---

                // Agora que o sexo é garantido, lemos o restante dos dados
                System.out.print("Informe a altura: ");
                altura = teclado.nextDouble();
                System.out.print("Informe o peso: ");
                peso = teclado.nextDouble();
                teclado.nextLine();

                // CÁLCULOS E CONTADORES
                contGeral++; // a) Total de pessoas

                if (sexo.equalsIgnoreCase("F")) {
                    contMulheres++; // b) Total de mulheres
                    if (peso < 60) {
                        contMulherPesoBaixo++; // d) Mulheres < 60kg
                    }
                } else {
                    contHomens++;
                    somaAlturaH += altura; // Para a média da alínea c
                }
            }

        } while (!sexo.equalsIgnoreCase("ZZZ"));

        // EXIBIÇÃO DOS RESULTADOS FINAIS
        System.out.println("\n--- RELATÓRIO FINAL ---");
        System.out.println("a) Quantidade de pessoas: " + contGeral);
        System.out.println("b) Quantidade de mulheres: " + contMulheres);

        if (contHomens > 0) {
            System.out.printf("c) Altura média dos homens: %.2f metros%n", (somaAlturaH / contHomens));
        } else {
            System.out.println("c) Não houve homens cadastrados.");
        }

        System.out.println("d) Mulheres com peso < 60kg: " + contMulherPesoBaixo);

        teclado.close();
    }
}