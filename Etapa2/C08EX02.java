package Etapa3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C08EX02{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Criando as Listas Dinâmicas
        List<String> listNomes = new ArrayList<>();
        List<Double> listNotas = new ArrayList<>();

        String nome, tempNome;
        double nota, tempNota;

        // 1. LEITURA DINÂMICA (Para quando o usuário digitar X)
        while (true) {
            System.out.print("Digite o nome do aluno (X para parar): ");
            nome = teclado.nextLine();
            if (nome.equalsIgnoreCase("X")) {
                break;
            }
            listNomes.add(nome);

            System.out.print("Digite a nota do aluno: ");
            nota = teclado.nextDouble();
            teclado.nextLine(); // Limpa o buffer
            listNotas.add(nota);
        }

        // ====================================================================
        // A) ORDEM ALFABÉTICA CRESCENTE (A a Z)
        // ====================================================================
        for (int aux = 0; aux < listNomes.size() - 1; aux++) {
            for (int x = 0; x < listNomes.size() - 1; x++) {
                if (listNomes.get(x).compareToIgnoreCase(listNomes.get(x + 1)) > 0) {
                    tempNome = listNomes.get(x);
                    listNomes.set(x, listNomes.get(x + 1));
                    listNomes.set(x + 1, tempNome);

                    tempNota = listNotas.get(x);
                    listNotas.set(x, listNotas.get(x + 1));
                    listNotas.set(x + 1, tempNota);
                }
            }
        }
        System.out.println("\n--- Lista: Ordem Alfabética Crescente (A-Z) ---");
        for (int i = 0; i < listNomes.size(); i++) {
            System.out.println(listNomes.get(i) + " - Nota: " + listNotas.get(i));
        }

        // ====================================================================
        // B) ORDEM ALFABÉTICA DECRESCENTE (Z a A)
        // ====================================================================
        for (int aux = 0; aux < listNomes.size() - 1; aux++) {
            for (int x = 0; x < listNomes.size() - 1; x++) {
                if (listNomes.get(x).compareToIgnoreCase(listNomes.get(x + 1)) < 0) {
                    tempNome = listNomes.get(x);
                    listNomes.set(x, listNomes.get(x + 1));
                    listNomes.set(x + 1, tempNome);

                    tempNota = listNotas.get(x);
                    listNotas.set(x, listNotas.get(x + 1));
                    listNotas.set(x + 1, tempNota);
                }
            }
        }
        System.out.println("\n--- Lista: Ordem Alfabética Decrescente (Z-A) ---");
        for (int i = 0; i < listNomes.size(); i++) {
            System.out.println(listNomes.get(i) + " - Nota: " + listNotas.get(i));
        }

        // ====================================================================
        // C) ORDEM DE NOTA CRESCENTE (Menor para Maior)
        // ====================================================================
        for (int aux = 0; aux < listNotas.size() - 1; aux++) {
            for (int x = 0; x < listNotas.size() - 1; x++) {
                if (listNotas.get(x) > listNotas.get(x + 1)) {
                    tempNome = listNomes.get(x);
                    listNomes.set(x, listNomes.get(x + 1));
                    listNomes.set(x + 1, tempNome);

                    tempNota = listNotas.get(x);
                    listNotas.set(x, listNotas.get(x + 1));
                    listNotas.set(x + 1, tempNota);
                }
            }
        }
        System.out.println("\n--- Lista: Ordem de Nota Crescente ---");
        for (int i = 0; i < listNomes.size(); i++) {
            System.out.println(listNomes.get(i) + " - Nota: " + listNotas.get(i));
        }

        // ====================================================================
        // D) ORDEM DE NOTA DECRESCENTE (Maior para Menor)
        // ====================================================================
        for (int aux = 0; aux < listNotas.size() - 1; aux++) {
            for (int x = 0; x < listNotas.size() - 1; x++) {
                if (listNotas.get(x) < listNotas.get(x + 1)) {
                    tempNome = listNomes.get(x);
                    listNomes.set(x, listNomes.get(x + 1));
                    listNomes.set(x + 1, tempNome);

                    tempNota = listNotas.get(x);
                    listNotas.set(x, listNotas.get(x + 1));
                    listNotas.set(x + 1, tempNota);
                }
            }
        }
        System.out.println("\n--- Lista: Ordem de Nota Decrescente ---");
        for (int i = 0; i < listNomes.size(); i++) {
            System.out.println(listNomes.get(i) + " - Nota: " + listNotas.get(i));
        }

        teclado.close();
    }
}