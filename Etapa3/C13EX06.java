//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX06 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String familia, nomeCompleto, finalDoNome;
        int contadorFamilia = 0;
        int tamanhoFamilia, tamanhoNome;

        System.out.print("Informe o nome da família a ser pesquisada (ex: Silva): ");
        familia = teclado.nextLine().trim();

        System.out.println("\nAgora, digite os 100 nomes completos:");


        for (int aux = 1; aux <= 5; aux++) {
            System.out.print("Informe o " + aux + "º nome completo: ");
            nomeCompleto = teclado.nextLine().trim();

            tamanhoFamilia = familia.length(); // Tamanho do sobrenome (Slide 24)
            tamanhoNome = nomeCompleto.length(); // Tamanho do nome completo (Slide 24)


            if (tamanhoNome >= tamanhoFamilia) {


                finalDoNome = nomeCompleto.substring(tamanhoNome - tamanhoFamilia);


                if (finalDoNome.equalsIgnoreCase(familia)) {
                    contadorFamilia++;
                }
            }
        }


        System.out.println("\nQuantidade de pessoas que pertencem à família " + familia + ": " + contadorFamilia);

        teclado.close();
    }
}