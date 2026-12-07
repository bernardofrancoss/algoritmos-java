package Etapa2;
//Bernardo de Sousa Franco

import java.util.Scanner;

public class C08EX10 {
    public static void main(String[] args) {
        String nomeInsumo, nomeMaior = "";
        double precoUnitario, quantidadeConsumida, custoParcial, custoTotal = 0, maiorCustoparcial = -1;
        int totalInsumos;
        Scanner arquivo = new Scanner(
                C08EX10.class.getResourceAsStream("arquivo.txt"));
        totalInsumos = arquivo.nextInt();
        arquivo.nextLine();
        for (int aux = 1; aux <= totalInsumos; aux++){
            nomeInsumo = arquivo.nextLine();

            quantidadeConsumida = arquivo.nextDouble();
            precoUnitario = arquivo.nextDouble();
            arquivo.nextLine();

            custoParcial = quantidadeConsumida * precoUnitario;
            custoTotal= custoTotal + custoParcial;

            if (custoParcial > maiorCustoparcial){
                maiorCustoparcial = custoParcial;
                nomeMaior = nomeInsumo;
            }
            System.out.printf("%d%n" +
                            "%s%n" +
                            "quantidade: %.0f%n" +
                            "preço unitário: %.2f%n" +
                            "custo Parcial: %.2f%n%n",
                    aux, nomeInsumo, quantidadeConsumida, precoUnitario, custoParcial);





        }
        System.out.println("--- RESULTADOS FINAIS ---");
        System.out.printf("Custo Total do projeto: R$ %.2f%n", custoTotal);
        System.out.printf("Média dos custos parciais: R$ %.2f%n", (custoTotal / totalInsumos));
        System.out.println("Insumo de maior custo parcial: "+nomeMaior);

        arquivo.close();


    }
}
