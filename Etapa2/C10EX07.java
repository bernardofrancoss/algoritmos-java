package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX07 {
    public static void main(String[] args) {
        long populacao;
        double contaminados = 1;
        int dias = 0, meses, anos;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.println("Informe a quantidade de pessoas da região (0 para sair): ");
            populacao = teclado.nextLong();

            if (populacao != 0){
                do {
                    contaminados += contaminados * 0.003;
                    dias++;
                } while (contaminados < populacao);

                anos = dias / 365;
                dias = dias % 365;
                meses = dias / 30;
                dias = dias % 30;

                System.out.println("Anos = "+anos+" Meses = "+meses+" Dias = "+dias);
                contaminados = 1;
                dias = 0;}

        } while (populacao != 0);

        teclado.close();
    }
}