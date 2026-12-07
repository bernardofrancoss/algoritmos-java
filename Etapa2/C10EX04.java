package Etapa2;
//Autor Bernardo de Sousa Franco

import java.util.Scanner;

public class C10EX04 {
    static void main(String[] args) {
        String nomeProd;
        double taxaBdi, quantidadeMaterial, precoUnitario, custoParcial, custoTotal = 0, valorBdi = 0, precofinal = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite FIM para finalizar o programa");
        System.out.println("Informe a taxa BDI: ");
        taxaBdi = teclado.nextDouble();
        teclado.nextLine();
        do {
            System.out.println("Informe o nome do Produto: ");
            nomeProd = teclado.nextLine();
            if (!nomeProd.equalsIgnoreCase("FIM")) {

                System.out.println("Informe a quantidade dos Material: ");
                quantidadeMaterial = teclado.nextDouble();

                System.out.println("Informe o preço unitario do produto: ");
                precoUnitario = teclado.nextDouble();
                teclado.nextLine();


                custoParcial = quantidadeMaterial * precoUnitario;
                custoTotal += custoParcial;

                System.out.println("O Custo parcial do(a)"+nomeProd+" é = "+custoParcial);



            }
            valorBdi = custoTotal * taxaBdi / 100;
            precofinal = custoTotal + valorBdi;
        } while (!nomeProd.equalsIgnoreCase("FIM"));
        System.out.println("O custo total é = "+custoTotal);
        System.out.println("O BDI é = "+valorBdi);
        System.out.println("O preço final é = "+precofinal);
        teclado.close();

    }
}
