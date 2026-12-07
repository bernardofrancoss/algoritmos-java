//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] nomeCidades = new String[5];
        String[] nomeEstado = new String[5];
        double[] numPopulacao = new double[5];
        String tempNome, tempEstado;
        double tempPopulacao;
        for (int aux = 0; aux < nomeEstado.length; aux++) {
            System.out.println("Informe o nome da cidade: ");
            nomeCidades[aux] = teclado.nextLine();
            System.out.println("Informe o número da população desta cidade: ");
            numPopulacao[aux] = teclado.nextDouble();
            teclado.nextLine();
            System.out.println("Informe o Estado em que se encontra a cidade: ");
            nomeEstado[aux] = teclado.nextLine();
        }
        for (int aux = 0; aux < nomeCidades.length - 1; aux++) {
            for (int x = 0; x < nomeCidades.length - 1; x++)

                if (numPopulacao[x] < numPopulacao[x + 1]) {
                    tempPopulacao = numPopulacao[x];
                    numPopulacao[x] = numPopulacao[x + 1];
                    numPopulacao[x + 1] = tempPopulacao;

                    tempNome = nomeCidades[x];
                    nomeCidades[x] = nomeCidades[x + 1];
                    nomeCidades[x + 1] = tempNome;

                    tempEstado = nomeEstado[x];
                    nomeEstado[x] = nomeEstado[x + 1];
                    nomeEstado[x + 1] = tempEstado;
                }
        }
        System.out.println("\n--- AS 10 MAIORES CIDADES ---");
        for (int aux = 0; aux < 10; aux++) {
            System.out.println((aux + 1) + "º - " + nomeCidades[aux] + " - " + nomeEstado[aux] + " - População: " + numPopulacao[aux]);
        }

        teclado.close();
    }
}