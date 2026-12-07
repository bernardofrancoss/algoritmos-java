//Autor:Bernardo de Sousa Franco
package Etapa2;

import java.util.Scanner;

public class C08EX04 {
    public static void main(String[] args) {
        String nome;
        int idade, cont1 = 0, cont2 = 0;
        Scanner teclado = new Scanner(System.in);
        for (int repeticao = 1; repeticao <= 100; repeticao++) {
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();
            System.out.println("informe sua Idade: ");
            idade = teclado.nextInt();
            teclado.nextLine();
            if (idade <= 18) {
                cont1++;
            } else
                cont2++;
        }
        System.out.println("Acima de 18: " + cont2 +
                "\nAbaixo de 18: " + cont1);
        teclado.close();

    }
}
