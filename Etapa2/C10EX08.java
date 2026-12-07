package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C10EX08 {
    public static void main(String[] args) {
        String cidade, cidadeMenorPop = "";
        long populacao, eleitores, homens, mulheres;
        long totalPop = 0, totalEleitores = 0, totalHomens = 0, menorPop = -1;
        int contCidades = 0, contMaisMulheres = 0;
        Scanner arquivo = new Scanner(
                C10EX08.class.getResourceAsStream("c10ex08.txt"));

        do {
            cidade = arquivo.nextLine();
            populacao = arquivo.nextLong();
            eleitores = arquivo.nextLong();
            homens = arquivo.nextLong();
            mulheres = arquivo.nextLong();
            if (arquivo.hasNextLine()) arquivo.nextLine();

            //a) Verificando se homens + mulheres difere da população
            if (homens + mulheres != populacao){
                System.out.println("ATENÇÃO: Soma difere da população de "+cidade+"!");}

            contCidades++;
            totalPop += populacao;
            totalEleitores += eleitores;
            totalHomens += homens;

            //e) Cidades com mais mulheres
            if (mulheres > homens){
                contMaisMulheres++;}

            //g) Cidade com menor população
            if (menorPop == -1 || populacao < menorPop){
                menorPop = populacao;
                cidadeMenorPop = cidade;}

        } while (!cidade.equalsIgnoreCase("Zimbabue de Minas"));

        System.out.println("Total de cidades = "+contCidades);
        System.out.println("População total = "+totalPop);
        System.out.printf("Percentual de eleitores = %.3f%%%n", (double) totalEleitores / totalPop * 100);
        System.out.println("Cidades com mais mulheres que homens = "+contMaisMulheres);
        System.out.println("Média de homens = "+(totalHomens / contCidades));
        System.out.println("Cidade com menor população = "+cidadeMenorPop);

        arquivo.close();
    }
}