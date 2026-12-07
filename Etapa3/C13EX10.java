//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX10 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nomeCompleto, nomeMaiusculo;
        int tamanhoNome;
        char letra;
        System.out.print("Informe o nome completo de uma pessoa: ");
        nomeCompleto = teclado.nextLine().trim();

        nomeMaiusculo = nomeCompleto.toUpperCase();

        tamanhoNome = nomeMaiusculo.length();

        for (int aux = 0; aux < tamanhoNome; aux++) {

            letra = nomeMaiusculo.charAt(aux);

            System.out.println(letra);
        }
        teclado.close();
    }
}