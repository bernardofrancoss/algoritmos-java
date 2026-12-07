package Etapa3;

import java.util.Scanner;

public class C08EX01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Criando os vetores com tamanho fixo (3 posições)
        String[] nomes = new String[3];
        double[] notas = new double[3];

        // Variáveis temporárias para as trocas
        String tempNome;
        double tempNota;

        // 1. LEITURA DOS DADOS
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = teclado.nextLine();
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
            teclado.nextLine(); // Limpa o buffer
        }

        // ====================================================================
        // A) ORDEM ALFABÉTICA CRESCENTE (A a Z) -> String
        // ====================================================================
        for (int aux = 0; aux < nomes.length - 1; aux++) {
            for (int x = 0; x < nomes.length - 1; x++) {
                if (nomes[x].compareToIgnoreCase(nomes[x + 1]) > 0) {
                    tempNome = nomes[x];
                    nomes[x] = nomes[x + 1];
                    nomes[x + 1] = tempNome;

                    tempNota = notas[x];
                    notas[x] = notas[x + 1];
                    notas[x + 1] = tempNota;
                }
            }
        }
        System.out.println("\n--- Ordem Alfabética Crescente (A-Z) ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i] + " - Nota: " + notas[i]);
        }

        // ====================================================================
        // B) ORDEM ALFABÉTICA DECRESCENTE (Z a A) -> String
        // ====================================================================
        for (int aux = 0; aux < nomes.length - 1; aux++) {
            for (int x = 0; x < nomes.length - 1; x++) {
                if (nomes[x].compareToIgnoreCase(nomes[x + 1]) < 0) {
                    tempNome = nomes[x];
                    nomes[x] = nomes[x + 1];
                    nomes[x + 1] = tempNome;

                    tempNota = notas[x];
                    notas[x] = notas[x + 1];
                    notas[x + 1] = tempNota;
                }
            }
        }
        System.out.println("\n--- Ordem Alfabética Decrescente (Z-A) ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i] + " - Nota: " + notas[i]);
        }

        // ====================================================================
        // C) ORDEM DE NOTA CRESCENTE (Menor para Maior) -> Número
        // ====================================================================
        for (int aux = 0; aux < notas.length - 1; aux++) {
            for (int x = 0; x < notas.length - 1; x++) {
                if (notas[x] > notas[x + 1]) {
                    tempNome = nomes[x];
                    nomes[x] = nomes[x + 1];
                    nomes[x + 1] = tempNome;

                    tempNota = notas[x];
                    notas[x] = notas[x + 1];
                    notas[x + 1] = tempNota;
                }
            }
        }
        System.out.println("\n--- Ordem de Nota Crescente (Menor para Maior) ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i] + " - Nota: " + notas[i]);
        }

        // ====================================================================
        // D) ORDEM DE NOTA DECRESCENTE (Maior para Menor) -> Número
        // ====================================================================
        for (int aux = 0; aux < notas.length - 1; aux++) {
            for (int x = 0; x < notas.length - 1; x++) {
                if (notas[x] < notas[x + 1]) {
                    tempNome = nomes[x];
                    nomes[x] = nomes[x + 1];
                    nomes[x + 1] = tempNome;

                    tempNota = notas[x];
                    notas[x] = notas[x + 1];
                    notas[x + 1] = tempNota;
                }
            }
        }
        System.out.println("\n--- Ordem de Nota Decrescente (Maior para Menor) ---");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i] + " - Nota: " + notas[i]);
        }

        teclado.close();
    }
}
