//Autor: Bernardo de Sousa Franco
//Função: Calcular pontuação de equipes de vôlei conforme regras da CBV.
package Etapa1;
import java.util.Scanner;
public class C06EX11 {
    public static void main(String[] args) {
        String equipe1, equipe2;
        int sets1, sets2;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Nome da Equipe 1:");
        equipe1 = teclado.nextLine();
        System.out.println("Sets ganhos pela Equipe 1:");
        sets1 = teclado.nextInt();
        teclado.nextLine(); // Limpar o buffer
        System.out.println("Nome da Equipe 2:");
        equipe2 = teclado.nextLine();
        System.out.println("Sets ganhos pela Equipe 2:");
        sets2 = teclado.nextInt();
        if (sets1 == 3) {
            if (sets2 < 2) {
                System.out.println("Pontos " + equipe1 + " = 3");
                System.out.println("Pontos " + equipe2 + " = 0");
            } else { // Placar 3 a 2
                System.out.println("Pontos " + equipe1 + " = 2");
                System.out.println("Pontos " + equipe2 + " = 1");
            }
        } else {
            
            if (sets2 == 3) {
                if (sets1 < 2) {
                    System.out.println("Pontos " + equipe1 + " = 0");
                    System.out.println("Pontos " + equipe2 + " = 3");
                } else { // Placar 2 a 3
                    System.out.println("Pontos " + equipe1 + " = 1");
                    System.out.println("Pontos " + equipe2 + " = 2");
                }
            } else { 
                System.out.println("Placar inválido!");
            }
        }

        teclado.close();
    }
}