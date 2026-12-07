//Autor: Bernardo de Sousa Franco
//Função: Calcular nota final e resultado de aluno (C06ex16).
package Etapa1;
import java.util.Scanner;
public class C06EX16 {
    public static void main(String[] args) {
        int faltas, idade, p1, p2;
        double n1, n2, n3, trabalho, mediaMaiores, notaFinal;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Faltas:");
        faltas = teclado.nextInt();
        System.out.println("Notas das 3 provas:");
        n1 = teclado.nextDouble();
        n2 = teclado.nextDouble();
        n3 = teclado.nextDouble();
        System.out.println("Nota do trabalho:");
        trabalho = teclado.nextDouble();
        System.out.println("Idade:");
        idade = teclado.nextInt();
        if (n1 <= n2 && n1 <= n3) mediaMaiores = (n2 + n3) / 2.0;
        else if (n2 <= n1 && n2 <= n3) mediaMaiores = (n1 + n3) / 2.0;
        else mediaMaiores = (n1 + n2) / 2.0;
        if (faltas <= 5) p1 = 3;
        else if (faltas <= 10) p1 = 2;
        else p1 = 1;
        if (idade <= 17) p2 = 1;
        else if (idade <= 50) p2 = 2;
        else p2 = 3;
        notaFinal = (mediaMaiores * p1) + (trabalho * p2);
        System.out.printf("Nota Final = %.2f\n", notaFinal);
        if (notaFinal <= 50) System.out.println("Resultado = Reprovado");
        else if (notaFinal <= 70) System.out.println("Resultado = Regular");
        else if (notaFinal <= 80) System.out.println("Resultado = Bom");
        else if (notaFinal <= 90) System.out.println("Resultado = Muito Bom");
        else System.out.println("Resultado = Excelente");
        teclado.close();
    }
}
