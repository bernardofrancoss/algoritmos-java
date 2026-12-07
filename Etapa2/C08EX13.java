package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX13 {
    public static void main(String[] args) {
        String cidade, cidadeMenorPop = "";
        long populacao, eleitores, homens, mulheres, menorPop = -1;
        int contMilhao = 0, contMaisMulheres = 0;
        Scanner arquivo = new Scanner(
                C08EX13.class.getResourceAsStream("c08ex13.txt"));

        for (int aux = 1; aux <= 5; aux++){
            cidade = arquivo.nextLine();
            populacao = arquivo.nextLong();
            eleitores = arquivo.nextLong();
            homens = arquivo.nextLong();
            mulheres = arquivo.nextLong();
            arquivo.nextLine();

            if (homens + mulheres != populacao){
                System.out.println("ATENÇÃO: Soma de homens e mulheres difere da população de "+cidade+"!");}

            double percEleitores = (double) eleitores / populacao * 100;
            System.out.printf("Percentual de eleitores de %s: %.1f%%%n", cidade, percEleitores);

            if (populacao > 1000000){
                contMilhao++;}

            if (mulheres > homens){
                contMaisMulheres++;}

            if (menorPop == -1 || populacao < menorPop){
                menorPop = populacao;
                cidadeMenorPop = cidade;}
        }

        System.out.println("--- RESULTADOS FINAIS ---");
        System.out.println("Total de cidades com mais de 1 milhão de habitantes: "+contMilhao);
        System.out.println("Cidades com mais mulheres que homens: "+contMaisMulheres);
        System.out.println("Cidade com menor população: "+cidadeMenorPop);

        arquivo.close();
    }
}