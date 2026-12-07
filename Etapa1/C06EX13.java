//Autor: Bernardo de Sousa Franco
//Função: Calcular a duração de um jogo (horas e minutos).
package Etapa1;
import java.util.Scanner;
public class C06EX13 {
    public static void main(String[] args) {
        int hInicial, mInicial, hFinal, mFinal, totalInicial, totalFinal, diferenca;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Hora inicial:");
        hInicial = teclado.nextInt();
        System.out.println("Minuto inicial:");
        mInicial = teclado.nextInt();
        System.out.println("Hora final:");
        hFinal = teclado.nextInt();
        System.out.println("Minuto final:");
        mFinal = teclado.nextInt();
        totalInicial = (hInicial * 60) + mInicial;
        totalFinal = (hFinal * 60) + mFinal;
        diferenca = totalFinal - totalInicial;
        if (diferenca >= 0) {
            System.out.println("O jogo durou " + (diferenca / 60) + " horas e " + (diferenca % 60) + " minutos");
        } else {
            System.out.println("Erro: A hora final deve ser maior que a inicial.");
        }
        teclado.close();
    }
}