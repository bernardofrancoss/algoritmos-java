//Autor: Bernardo de Sousa Franco
//Função: Gerar cupom fiscal de venda de carnes (C07ex06).
package Etapa1;
import java.util.Scanner;
public class C07EX06 {
    public static void main(String[] args) {
        int tipo;
        double kg, precoTotal, desconto = 0;
        String nomeCarne = "", cartao;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Tipo: 1-File Duplo, 2-Alcatra, 3-Picanha");
        tipo = teclado.nextInt();
        System.out.println("Quantidade (Kg):");
        kg = teclado.nextDouble();
        teclado.nextLine();
        System.out.println("Pagamento com cartão Tabajara? (S/N)");
        cartao = teclado.nextLine();
        switch (tipo) {
            case 1:
                nomeCarne = "File Duplo";
                precoTotal = (kg <= 5) ? kg * 4.90 : kg * 5.80;
                break;
            case 2:
                nomeCarne = "Alcatra";
                precoTotal = (kg <= 5) ? kg * 5.90 : kg * 6.80;
                break;
            case 3:
                nomeCarne = "Picanha";
                precoTotal = (kg <= 5) ? kg * 6.90 : kg * 7.80;
                break;
            default:
                precoTotal = 0;
                break;
        }
        if (cartao.equalsIgnoreCase("S")) desconto = precoTotal * 0.05;
        System.out.println("\n--- CUPOM FISCAL ---");
        System.out.println("Carne: " + nomeCarne);
        System.out.println("Quantidade: " + kg + "Kg");
        System.out.println("Preço Total: R$ " + precoTotal);
        System.out.println("Cartão Tabajara: " + cartao.toUpperCase());
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Valor a Pagar: R$ " + (precoTotal - desconto));
        teclado.close();
    }
}