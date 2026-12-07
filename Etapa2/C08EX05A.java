//Autor: Bernardo de Sousa Franco.
//Função: Contar votos com empate, 2º turno e votos nulos.
package Etapa2;

import java.util.Scanner;

public class C08EX05A {
    public static void main(String[] args) {
        double candidato;
        int cont1 = 0, cont2 = 0, cont3 = 0, contNulo = 0;
        Scanner teclado = new Scanner(System.in);

        //1º turno
        for (int repet = 1; repet <= 100; repet++){
            System.out.println("Informe seu candidato 1, 2 ou 3: ");
            candidato = teclado.nextDouble();
            if (candidato == 1){
                cont1++;}
            else if (candidato == 2){
                cont2++;}
            else if (candidato == 3){
                cont3++;}
            else if (candidato == 0){
                contNulo++;}
        }

        System.out.println("O candidato Fulano teve "+cont1+" votos." +
                "\nO candidato Ciclano teve "+cont2+" votos." +
                "\nO candidato Beltrano teve "+cont3+" votos." +
                "\nVotos nulos: "+contNulo);

        //Verificando anulação
        int votosValidos = cont1 + cont2 + cont3;
        if (contNulo > votosValidos){
            System.out.println("Eleição ANULADA! Votos nulos ("+contNulo+") superam os votos válidos ("+votosValidos+").");}
        else {
            if (cont1 > cont2 && cont1 > cont3){
                System.out.println("Candidato Fulano ganhou as eleições, com "+cont1+" votos.");}
            else if (cont2 > cont1 && cont2 > cont3){
                System.out.println("Candidato Ciclano ganhou as eleições, com "+cont2+" votos.");}
            else if (cont3 > cont1 && cont3 > cont2){
                System.out.println("Candidato Beltrano ganhou as eleições, com "+cont3+" votos.");}
            else {
                System.out.println("Houve empate! Realizando 2º turno...");

                //Definindo quem entra no 2º turno (1 = entra, 0 = não entra)
                int fulano2T = 0, ciclano2T = 0, beltrano2T = 0;
                if (cont1 == cont2){ fulano2T = 1; ciclano2T = 1;}
                if (cont1 == cont3){ fulano2T = 1; beltrano2T = 1;}
                if (cont2 == cont3){ ciclano2T = 1; beltrano2T = 1;}

                System.out.print("Candidatos no 2º turno: ");
                if (fulano2T == 1) System.out.print("Fulano(1) ");
                if (ciclano2T == 1) System.out.print("Ciclano(2) ");
                if (beltrano2T == 1) System.out.print("Beltrano(3) ");
                System.out.println();

                //2º turno
                int cont1b = 0, cont2b = 0, cont3b = 0, contNulo2 = 0;
                for (int repet = 1; repet <= 100; repet++){
                    System.out.println("2º TURNO - Informe seu candidato: ");
                    candidato = teclado.nextDouble();
                    if (candidato == 1 && fulano2T == 1){
                        cont1b++;}
                    else if (candidato == 2 && ciclano2T == 1){
                        cont2b++;}
                    else if (candidato == 3 && beltrano2T == 1){
                        cont3b++;}
                    else if (candidato == 0){
                        contNulo2++;}
                }

                System.out.println("Resultado do 2º turno:" +
                        "\nVotos nulos: "+contNulo2);
                if (fulano2T == 1) System.out.println("Fulano: "+cont1b+" votos.");
                if (ciclano2T == 1) System.out.println("Ciclano: "+cont2b+" votos.");
                if (beltrano2T == 1) System.out.println("Beltrano: "+cont3b+" votos.");

                //Verificando anulação do 2º turno
                int votosValidos2 = cont1b + cont2b + cont3b;
                if (contNulo2 > votosValidos2){
                    System.out.println("2º turno ANULADO! Votos nulos ("+contNulo2+") superam os votos válidos ("+votosValidos2+").");}
                else {
                    if (cont1b > cont2b && cont1b > cont3b){
                        System.out.println("Candidato Fulano venceu o 2º turno, com "+cont1b+" votos.");}
                    else if (cont2b > cont1b && cont2b > cont3b){
                        System.out.println("Candidato Ciclano venceu o 2º turno, com "+cont2b+" votos.");}
                    else if (cont3b > cont1b && cont3b > cont2b){
                        System.out.println("Candidato Beltrano venceu o 2º turno, com "+cont3b+" votos.");}
                    else {
                        System.out.println("Empate no 2º turno! Eleição sem vencedor definido.");}
                }
            }
        }
        teclado.close();
    }
}