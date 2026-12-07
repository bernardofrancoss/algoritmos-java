//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C12EX27 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Criação das listas para armazenar os dados de forma dinâmica
        List<Double> listCpf = new ArrayList<Double>();
        double cpf;
        List<String> listendereco = new ArrayList<String>();
        String endereco;

        // 1. ESTRUTURA DE REPETIÇÃO (CADASTRO): Cadastra CPFs e Endereços até que o CPF digitado seja 0
        do {
            System.out.print("Digite um CPF (0 Para encerrar): ");
            cpf = teclado.nextDouble();

            if (cpf != 0) {
                listCpf.add(cpf); // .add() adiciona o item no fim da lista
                teclado.nextLine(); // Limpa o buffer do teclado
                System.out.print("Informe seu endereço: ");
                endereco = teclado.nextLine();
                listendereco.add(endereco);
            }
        } while (cpf != 0);

        // 2. BUSCA NA LISTA: Pede um CPF e varre a lista para encontrar em qual posição ele está
        System.out.print("\nInforme um CPF para pesquisar na lista: ");
        cpf = teclado.nextDouble();
        teclado.nextLine();

        int pos = -1; // -1 significa que o CPF não foi encontrado inicialmente

        for (int aux = 0; aux < listCpf.size(); aux++) {
            if (listCpf.get(aux) == cpf) { // .get(aux) pega o CPF da posição atual do laço
                pos = aux; // Guarda a posição onde o CPF foi achado
                break;     // Para a busca imediatamente
            }
        }

        // 3. TOMADA DE DECISÃO (SE NÃO ENCONTRAR): Oferece a opção de cadastrar o novo CPF
        if (pos == -1) {
            System.out.println("CPF não encontrado.");
            System.out.print("Quer adiciona-lo a lista junto com endereço? (S/N): ");
            String resp = teclado.next();
            teclado.nextLine();

            if (resp.equalsIgnoreCase("S")) {
                listCpf.add(cpf);
                System.out.print("Informe o novo endereço: ");
                endereco = teclado.nextLine();
                listendereco.add(endereco);
            }
            
        }
        // 4. TOMADA DE DECISÃO (SE ENCONTRAR): Oferece a opção de Atualizar (A) ou Remover (R)
        else {
            System.out.println("CPF encontrado na posição: " + pos);
            System.out.print("Você quer Atualizar o endereço, ou remover o CPF e endereço? (A/R): ");
            String resp1 = teclado.next();
            teclado.nextLine();

            // Atualização: Modifica o endereço usando a posição encontrada
            if (resp1.equalsIgnoreCase("A")) {
                System.out.print("Informe o novo endereço: ");
                endereco = teclado.nextLine();
                listendereco.set(pos, endereco); // .set() substitui o valor antigo pelo novo
                System.out.println("Endereço atualizado na lista.");
            }

            // Remoção: Exclui o CPF e o endereço correspondentes da lista
            if (resp1.equalsIgnoreCase("R")) {
                listCpf.remove(pos); // .remove() deleta o item da lista
                listendereco.remove(pos);
                System.out.println("Endereço e CPF foram removidos.");
            }

            // 5. EXIBIÇÃO: Mostra os dados restantes na tela
            System.out.println("\n--- Lista Atualizada ---");
            for (int aux = 0; aux < listCpf.size(); aux++) {
                System.out.println("CPF: " + listCpf.get(aux) + " | Endereço: " + listendereco.get(aux));
            }
        }

        teclado.close(); // Fecha o leitor do teclado
    }
}