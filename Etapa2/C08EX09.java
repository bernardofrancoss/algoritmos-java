package Etapa2;
//Autor:Bernardo de Sousa Franco

import java.util.Formattable;
import java.util.Scanner;

//Função:
public class C08EX09 {
    public static void main(String[] args) {
        String nome;
        int quantidadePessoas, sexo, idade, somaM = 0, somaF = 0, mediaM, mediaF, contM = 0, contF = 0;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe a Quantidade de Pessoas: ");
        quantidadePessoas = teclado.nextInt();

        for (int aux = 1; aux <= quantidadePessoas; aux++) {
            System.out.println("Informe seu sexo (1) para masculino, (2) para feminino: ");
            sexo = teclado.nextInt();
            teclado.nextLine();

            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();

            System.out.println("Informe sua idade: ");
            idade = teclado.nextInt();


            if (sexo == 1) {
                contM++;
                somaM += idade;
                System.out.println();
                System.out.println("Nome = " + nome + " Idade = " + idade + " Sexo = M");
                System.out.println(" ");

            } else {
                contF++;
                somaF += idade;
                System.out.println();
                System.out.println("Nome = " + nome + " Idade = " + idade + " Sexo = F");
                System.out.println(" ");


            }
            //Soma para fazer a media das idades.
        }
        mediaM = somaM / contM;
        mediaF = somaF / contF;
        System.out.println("Média idade Homens: " + mediaM + "\nMédia idade Mulheres: " + mediaF);
    }
}
