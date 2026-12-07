//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C12EX26 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Criação das listas dinâmicas para armazenar nomes e salários paralelamente
        List<Double> listSalario = new ArrayList<Double>();
        double salario = 0, ajusteSalario;
        List<String> listNomes = new ArrayList<String>();
        String nome;

        // 1. LAÇO DE REPETIÇÃO (CADASTRO): Lê nomes e salários até que o nome digitado seja "X"
        do {
            System.out.print("Digite o nome do funcionario (X para encerrar): ");
            nome = teclado.nextLine();

            // Se o nome não for "X" (ignorando maiúsculas/minúsculas), adiciona os dados nas listas
            if (!nome.equalsIgnoreCase("X")) {
                listNomes.add(nome); // .add() insere o nome no fim da lista

                System.out.print("Informe o salario do Funcionario: ");
                salario = teclado.nextDouble();
                listSalario.add(salario); // .add() insere o salário no fim da lista

                teclado.nextLine(); // Limpa o buffer do teclado (consome o "Enter")
            }
        } while (!nome.equalsIgnoreCase("X"));

        // 2. ENTRADA DO REAJUSTE: Pede a porcentagem de aumento (ex: 10 para 10%)
        System.out.print("\nInforme o Indice do reajuste salarial (%): ");
        ajusteSalario = teclado.nextDouble();

        // 3. PROCESSAMENTO (REAJUSTE CONDICIONAL): Percorre a lista de salários
        for (int aux = 0; aux < listSalario.size(); aux++) {
            // Se o salário atual da posição 'aux' for menor que 1000...
            if (listSalario.get(aux) < 1000) {
                // ...calcula o novo valor e atualiza a posição usando o .set()
                listSalario.set(aux, listSalario.get(aux) * (1 + ajusteSalario / 100.0));
            }
        }

        // 4. EXIBIÇÃO DOS RESULTADOS: Percorre as listas mostrando os nomes e salários atualizados
        System.out.println("\n--- Lista de Funcionários e Salários ---");
        for (int aux = 0; aux < listSalario.size(); aux++) {
            // .get(aux) busca o elemento correspondente à posição atual do laço
            System.out.println("Nome: " + listNomes.get(aux) + " | Salário: R$ " + listSalario.get(aux));
        }

        teclado.close(); // Fecha o Scanner para liberar recursos do sistema
    }
}