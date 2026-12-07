//Autor: Bernardo de Sousa Franco
//Função: Ler o nome e idade de 50 alunos
package Etapa2;

import java.util.Scanner;

public class C08EX07 {
    public static void main(String[] args) {
        String nome;
        int idade, cont1 = 0, cont2 = 0, soma = 0, media;
        Scanner teclado = new Scanner(System.in);

        for (int aux = 1; aux <= 50; aux++) {

            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();

            System.out.println("Informe sua idade: ");
            idade = teclado.nextInt();
            teclado.nextLine();

            System.out.println(nome+" "+idade);
            soma += idade;

            if (idade <= 12) {
                cont1++;
            }
            if (idade > 30) {
                cont2++;
            }

        }
        media = soma / 5;

        System.out.println("Alunos que tem ate 12 anos : " + cont1 +
                "\nAlunos acima de 30 anos: " + cont2 +
                "\nMédia das idades Informadas:" + media);
        teclado.close();
    }
}
