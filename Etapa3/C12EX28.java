//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C12EX28 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Criação das listas dinâmicas para nomes e RAs (Registros Acadêmicos)
        List<String> listNome = new ArrayList<String>();
        String nome;
        List<String> listRA = new ArrayList<String>();
        String registro, tempNome = " ", tempRa = " ";
        int pos = -1;

        // 1. LAÇO DE REPETIÇÃO (CADASTRO): Lê nomes e RAs até que o nome seja "X"
        do {
            System.out.println("Informe seu nome (X para finalizar):");
            nome = teclado.nextLine();
            if (!nome.equalsIgnoreCase("X")) {
                listNome.add(nome);
                System.out.println("Informe seu RA:");
                registro = teclado.nextLine();
                listRA.add(registro);
            }
        } while (!nome.equalsIgnoreCase("X"));

        // 2. ORDENAÇÃO ALFABÉTICA (BUBBLE SORT): Organiza as duas listas simultaneamente
        // Usa dois laços para comparar os nomes vizinhos
        for (int aux = 0; aux < listNome.size() - 1; aux++) {
            for (int x = 0; x < listNome.size() - 1; x++) {

                // .compareToIgnoreCase() > 0 significa que o nome atual vem DEPOIS do próximo no alfabeto
                if (listNome.get(x).compareToIgnoreCase(listNome.get(x + 1)) > 0) {

                    // Inverte a posição dos NOMES usando uma variável temporária
                    tempNome = listNome.get(x);
                    listNome.set(x, listNome.get(x + 1));
                    listNome.set(x + 1, tempNome);

                    // Inverte os RAs na mesma posição para manter o RA certo com o nome certo
                    tempRa = listRA.get(x);
                    listRA.set(x, listRA.get(x + 1));
                    listRA.set(x + 1, tempRa);
                }
            }
        }

        // 3. BUSCA NA LISTA JÁ ORDENADA: Procura por um nome digitado pelo usuário
        System.out.println("Informe um nome para ver a posição na lista:");
        nome = teclado.nextLine();
        for (int aux = 0; aux < listNome.size(); aux++) {
            if (nome.equalsIgnoreCase(listNome.get(aux))) {
                pos = aux; // Guarda a posição onde foi encontrado
                break;
            }
        }

        // 4. EXIBIÇÃO DO RESULTADO DA BUSCA
        if (pos == -1) {
            System.out.println("Nome não encontrado.");
        }
        else {
            // Mostra a posição humana (pos + 1), já que as listas em Java começam no 0
            System.out.println("O nome " + listNome.get(pos) + " se encontra na posição: " + (pos + 1) + " e o respectivo RA é: " + listRA.get(pos));
        }

        // 5. EXIBIÇÃO DA LISTA COMPLETA: Imprime todos os alunos em ordem alfabética
        System.out.println("Lista de nomes e RA em ordem Alfabetica:");

        for (int aux = 0; aux < listNome.size(); aux++) {
            System.out.println(listNome.get(aux) + " - " + listRA.get(aux));
        }

        teclado.close();
    }
}