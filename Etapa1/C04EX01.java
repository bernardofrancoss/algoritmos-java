package Etapa1;

import java.util.Scanner;

//Autor: Bernardo de Sousa Franco
public class C04EX01 {
    static void main(String[] args) {
        String sobrenome, primeironome, segundonome;
        int idade;
        Scanner teclado = new Scanner (System.in);
        System.out.println("informe seu sobrenome: ");
        sobrenome = teclado.nextLine();
        System.out.println("informe seu primeironome: ");
        primeironome = teclado.nextLine();
        System.out.println("informe seu segundonome: ");
        segundonome = teclado.nextLine();
        System.out.println("informe sua idade: ");
        idade = teclado.nextInt();
        System.out.println();
        System.out.println(sobrenome+", "+primeironome+" "+segundonome);
        System.out.println();
        System.out.println("Idade: "+ idade+" "+"anos");
        teclado.close();




    }
}
