//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX24 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] nomes = new String[5];
        int [] pontos = new int[5];
        int tempPonto, pos = -1;
        String tempNome, nomeEquipe = " ";
        for (int aux = 0; aux < pontos.length; aux++){
            System.out.print("Informe o nome da equipe: ");
            nomes[aux] = teclado.nextLine();
            System.out.print("Informe a pontuação Final da esquipe: ");
            pontos[aux] = teclado.nextInt();
            teclado.nextLine();
        }
        for (int aux = 0; aux < pontos.length - 1; aux++){
            for (int x = 0; x < pontos.length - 1; x++){
                if (pontos[x] < pontos[x+1]){

                    tempPonto = pontos[x];
                    pontos[x] = pontos[x+1];
                    pontos[x+1] = tempPonto;

                    tempNome = nomes[x];
                    nomes[x] = nomes[x+1];
                    nomes[x+1] = tempNome;
                }
            }
        }
        for (int aux = 0; aux < pontos.length; aux++){
            System.out.println("Equipe: "+nomes[aux]+" - Pontos: "+pontos[aux]);
        }
        System.out.print("Informe o nome de uma equipepara descobrir sua colocação: ");
        nomeEquipe = teclado.nextLine();
        for (int aux = 0; aux < pontos.length; aux++){
        if (nomeEquipe.equalsIgnoreCase(nomes[aux])){
            pos = aux +1;
            break;
            }
        }
        if (pos == -1){
            System.out.println("nome não encontrado");
        } else if (pos <= 4) {
            System.out.println("A equipe ficou na posição "+pos+" e esta na libertadores ");
        } else if (pos <= 12) {
            System.out.println("A equipe ficou na posição "+pos+" e esta na Copa Sul-americana");
        }else{
            System.out.println("A equipe ficou na posição "+pos+" e foi rebaixada");
        }
        teclado.close();


    }
}
