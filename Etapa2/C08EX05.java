//Autor: Bernardo de Sousa Franco.
//Função: Contar votos.
package Etapa2;

import java.util.Scanner;

public class C08EX05 {
    public static void main(String[] args) {
        double candidato;
        //Declando os contadores dos votos.
        int cont1 = 0, cont2 = 0, cont3 = 0;
        Scanner teclado = new Scanner(System.in);
        //Declarando o número de votos de cada candito e fazendo a contagem.
        for (int repet = 1; repet <= 5; repet++){
            System.out.println("Informe seu candidato 1, 2 ou 3: ");
            candidato = teclado.nextDouble();
            if (candidato == 1){
                cont1++;}
            if (candidato == 2){
                cont2++;}
            if (candidato == 3){
                cont3++;}
        }
        //Imprimindo o número de votos de cada candidato.
        System.out.println("O candidato Funalo teve "+cont1+" votos." +
                "\nO candidato Ciclano teve "+cont2+" votos." +
                "\nO candidato 3 teve "+cont3+" votos.");
        //Mostrando o candidato vencerdor das eleições.
        if (cont1 > cont2 & cont1 > cont3){
            System.out.println("Candidato Funalo ganhou as eleições, com "+cont1+" vontos.");}
        if (cont2 > cont1 & cont2 > cont3){
            System.out.println("Candidato Ciclano ganhou as eleições, com "+cont2+" vontos.");}
        if (cont3 > cont1 & cont3 > cont2){
            System.out.println("Candidato Beltrano ganhou as eleições, com "+cont3+" vontos.");}
        teclado.close();



        }


    }

