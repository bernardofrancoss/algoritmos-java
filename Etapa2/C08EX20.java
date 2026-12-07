package Etapa2;

//Autor: Bernardo de Sousa Franco

import java.util.Scanner;

public class C08EX20 {
    public static void main(String[] args) {
        int numero;
        double termo = 1, soma = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor de do termo (N): ");
        numero = teclado.nextInt();
        for (int aux = 1; aux <= numero; aux++){
            System.out.println(termo);
            soma += termo;
            termo *= 2;

        }
        System.out.println("A soma dos " + numero + " primeiros termos é: " + soma);

        teclado.close();

    }

}

