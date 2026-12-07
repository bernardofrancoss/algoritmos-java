//Autor: Bernardo de Sousa Franco
//Função: Avaliar aptidão de programador com base em questionário (C06ex17).
package Etapa1;
import java.util.Scanner;
public class C06EX17 {
    public static void main(String[] args) {
        boolean r1, r2, r3, r4, r5, r6, r7, r8, r9, apto = true;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Responda true para VERDADEIRO ou false para FALSO:");
        System.out.print("1) Tem curso técnico? "); r1 = teclado.nextBoolean();
        System.out.print("2) Tem curso superior? "); r2 = teclado.nextBoolean();
        System.out.print("3) Tem menos de 3 anos de experiência? "); r3 = teclado.nextBoolean();
        System.out.print("4) Se considera criativo? "); r4 = teclado.nextBoolean();
        System.out.print("5) Prefere liderar a ser liderado? "); r5 = teclado.nextBoolean();
        System.out.print("6) Prefere trabalhar sozinho? "); r6 = teclado.nextBoolean();
        System.out.print("7) É autodidata? "); r7 = teclado.nextBoolean();
        System.out.print("8) Aceitaria R$ 1500 iniciais? "); r8 = teclado.nextBoolean();
        System.out.print("9) Só aceitaria trabalhar na grande BH? "); r9 = teclado.nextBoolean();
        if (r4 == false || r6 == true || r7 == false || r9 == true) apto = false;
        if (r1 == true && r2 == false && r3 == true) apto = false;
        if (r5 == true && r8 == true) apto = false;
        if (apto) {
            System.out.println("O candidato está APTO.");
        } else {
            System.out.println("O candidato NÃO ESTÁ APTO.");
        }
        teclado.close();
    }
}
