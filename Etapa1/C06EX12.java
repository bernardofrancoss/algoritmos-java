//Autor: Bernardo de Sousa Franco
//Função: Calcular custos de embalagem e estocagem de bolas de futebol.
package Etapa1;
import java.util.Scanner;
public class C06EX12 {
    public static void main(String[] args) {
        int prod, defeito, meses;
        double precoCaixa, aluguel,totalCaixas, totalGalpoes;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Quantidade de bolas produzidas:");
        prod = teclado.nextInt();
        System.out.println("Quantidade de bolas com defeito:");
        defeito = teclado.nextInt();
        System.out.println("Preço unitário da caixa:");
        precoCaixa = teclado.nextDouble();
        System.out.println("Meses até a Copa:");
        meses = teclado.nextInt();
        System.out.println("Valor mensal do aluguel:");
        aluguel = teclado.nextDouble();
        totalCaixas = Math.ceil((prod - defeito) / 10.0);
        totalGalpoes = Math.ceil(totalCaixas / 850.0);
        if (prod > defeito) {
            System.out.printf("Custo total de embalagem = R$%.2f\n", totalCaixas * precoCaixa);
            System.out.printf("Custo total de estocagem = R$%.2f\n", totalGalpoes * aluguel * meses);
            System.out.printf("Custo Total = R$%.2f\n", (totalCaixas * precoCaixa) + (totalGalpoes * aluguel * meses));
        } else {
            System.out.println("Produção insuficiente para venda.");
        }

        teclado.close();
    }
}
