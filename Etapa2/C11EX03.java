package Etapa2;
import java.util.Scanner;
public class C11EX03 {
    //Autor: Bernardo de Sousa Franco
    static void main(String[] args) {
        int cont = 0, soma1 = 0, soma2 = 0, soma3 = 0;
        double dia, pontos;
        String placa;
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o dia: ");
        dia = teclado.nextDouble();
        teclado.nextLine();
        while (dia != 99) {
            System.out.print("Digite a placa do veículo: ");
            placa = teclado.nextLine();
            System.out.print("Digite a pontuação: " +
                    "\n 3 pontos, 5 pontos, 8 pontos: ");
            pontos = teclado.nextDouble();

            //LETRA A
            if (pontos == 3) {
                System.out.println("Placa: " + placa + ", Valor: R$ " + 42.00);
                soma1 += 42.00;
            } else if (pontos == 5) {
                System.out.println("Placa: " + placa + ", Valor: R$ " + 108.00);
                soma2 += 108.00;
            } else if (pontos == 8) {
                System.out.println("Placa: " + placa + ", Valor: R$ " + 479.00);
                soma3 += 479.00;
            }
            //LETRA B
            if (pontos == 8 && dia < 15) {
                cont++;
            }
            System.out.print("Digite o dia: ");
            dia = teclado.nextDouble();
            teclado.nextLine();
        }
        System.out.println("Quantidade de multas de pontuação 8 da primeira quinzena = " + cont);
        System.out.println("Valor total das multas = R$ " + (soma1 + soma2 + soma3));
        teclado.close();
    }
}