//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX08 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nomeCompleto, abnt = "";
        String[] partesDoNome;
        int totalPalavras;

        System.out.print("Informe o nome completo do autor: ");
        nomeCompleto = teclado.nextLine().trim(); // .trim() limpa espaços nas pontas (Slide 24)


        partesDoNome = nomeCompleto.split(" ");
        totalPalavras = partesDoNome.length;

        abnt = partesDoNome[totalPalavras - 1].toUpperCase() + ", ";


        for (int i = 0; i < totalPalavras - 1; i++) {


            if (!partesDoNome[i].equalsIgnoreCase("de") &&
                    !partesDoNome[i].equalsIgnoreCase("da") &&
                    !partesDoNome[i].equalsIgnoreCase("do") &&
                    !partesDoNome[i].equalsIgnoreCase("das")) {

                abnt = abnt + partesDoNome[i].toUpperCase().charAt(0) + ". "; // (Slide 24)
            }
        }


        System.out.println("=> " + abnt.trim());

        teclado.close();
    }
}