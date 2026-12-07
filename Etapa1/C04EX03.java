package Etapa1;
//Autor: Bernardo de Sousa Franco
// Calcular Poluentes
import java.util.Scanner;
public class C04EX03 {
    public static void main(String[] args) {
        int poluente1, poluente2;
        double valorM1, valorM2, valorM3;
        Scanner teclado = new Scanner(System.in);
        //Entrada de dados:
        System.out.println("Digite o limite mínimo de poluentes emitidos (ex: 1500): ");
        poluente1 = teclado.nextInt();
        System.out.println("Digite o limite máximo de poluentes emitidos (ex: 3000): ");
        poluente2 = teclado.nextInt();
        System.out.println("Digite o valor da multa para o mínimo de poluentes emitidos : ");
        valorM1 = teclado.nextDouble();
        System.out.println("Digite o valor da multa para o máximo de poluentes emitidos : ");
        valorM2 = teclado.nextDouble();
        System.out.println("Digite o valor da multa para quem ultrapassar o valor máximo de poluentes emitidos: ");
        valorM3 = teclado.nextDouble();
        //Saída de dados:
        System.out.println();
        System.out.println("_____________________________________________________________________________________");
        System.out.println("              Quantidade de Poluente Emitido x Valor da Multa         ");
        System.out.println("_____________________________________________________________________________________");
        System.out.println("Até "+poluente1+" multa de R$"+valorM1);
        System.out.println("_____________________________________________________________________________________");
        System.out.println("Entre "+poluente1+" até "+poluente2+" multa de R$"+valorM2);
        System.out.println("_____________________________________________________________________________________");
        System.out.println("Acima de "+poluente2+" multa de R$"+valorM3+" por poluente emitido");
        System.out.println("_____________________________________________________________________________________");
        teclado.close();
        
    }
}
