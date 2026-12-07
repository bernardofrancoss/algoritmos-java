package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX12 {
    public static void main(String[] args) {
        int codigo;
        int cont1 = 0, cont2 = 0, cont3 = 0, cont4 = 0, cont5 = 0;
        Scanner teclado = new Scanner(System.in);

        for (int aux = 1; aux <= 1000; aux++){
            System.out.println("Informe o código do modelo vendido (1 a 5): ");
            codigo = teclado.nextInt();
            if (codigo == 1){
                cont1++;}
            else if (codigo == 2){
                cont2++;}
            else if (codigo == 3){
                cont3++;}
            else if (codigo == 4){
                cont4++;}
            else if (codigo == 5){
                cont5++;}
        }

        double faturamento = (cont1 * 1565.00) + (cont2 * 1890.00) +
                (cont3 * 2150.00) + (cont4 * 2963.00) +
                (cont5 * 3750.00);

        System.out.println("Produto 1 (A2450): "+cont1+" vendas." +
                "\nProduto 2 (B2356): "+cont2+" vendas." +
                "\nProduto 3 (C3900): "+cont3+" vendas." +
                "\nProduto 4 (D4100): "+cont4+" vendas." +
                "\nProduto 5 (E6749): "+cont5+" vendas." +
                "\nFaturamento total: R$"+faturamento);

        teclado.close();
    }
}