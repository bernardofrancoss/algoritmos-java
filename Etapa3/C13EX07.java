//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX07 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nomeCompleto, ultimoSobrenome;
        int posicaoUltimoEspaco;

        System.out.print("Informe o nome completo de uma pessoa: ");
        nomeCompleto = teclado.nextLine().trim();


        posicaoUltimoEspaco = nomeCompleto.lastIndexOf(" ");


        if (posicaoUltimoEspaco != -1) {
            ultimoSobrenome = nomeCompleto.substring(posicaoUltimoEspaco + 1); // (Slide 24)
        } else {
            ultimoSobrenome = nomeCompleto;
        }


        System.out.println("=> " + ultimoSobrenome.toUpperCase());

        teclado.close();
    }
}