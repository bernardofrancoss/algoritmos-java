package Etapa2;
//Autor Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX02 {
    static void main(String[] args) {
        int cont1 = 0, cont2 = 0;
        double valores, media, soma = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite 0 para finalizar o programa. ");
        System.out.println();
        do {
            System.out.println("Informe o valores recebidos pelos serviços prestados: ");
            valores = teclado.nextDouble();
            if (valores != 0) {
                soma += valores;
                cont2++;}


            if ( valores > 1000){
                cont1++;
            }

        } while (valores != 0);
        media = soma / cont2;
        System.out.println("Valor total recebido = "+soma);
        System.out.println("Média dos valores recebidos = "+media);
        System.out.println("Quantidade de valores acima de 1000.00 = "+cont1);
        teclado.close();
    }
}

