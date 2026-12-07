//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] quatdeVet = new int[100];
        String[] placas = new String[quatdeVet.length];
        String[] nomes = new String[quatdeVet.length];
        int numEstacionamento = -1;
        String nomePlaca = " ";
        for (int aux = 0; aux < placas.length; aux++) {
            System.out.println("Informe o nome do morador do predio: ");
            nomes[aux] = teclado.nextLine();
            System.out.println("Informe a placa do carro do Morador do predio: ");
            placas[aux] = teclado.nextLine();
        }
        System.out.println("Informe o nome ou placa do carro, de um morador para descobrir sua vaga de estacionamento: ");
        nomePlaca = teclado.nextLine();
        for (int aux = 0; aux < placas.length; aux++) {

            if (nomePlaca.equalsIgnoreCase(nomes[aux]) || nomePlaca.equalsIgnoreCase(placas[aux])) {
                numEstacionamento = aux;
                break;
            }
        }
        if (numEstacionamento == -1){
            System.out.println("Morador não encontrado, PROIBIDO ESTACIONAR");
        }
        else {
        System.out.println("A vaga do estacionamento do morador solicitado é "+numEstacionamento);
        }
        teclado.close();
    }
}
