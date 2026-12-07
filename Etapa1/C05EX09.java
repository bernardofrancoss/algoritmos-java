//Autor: Bernardo de Sousa Franco
//Função: Calcular média ponderada.
package Etapa1;
import java.util.Scanner;
public class C05EX09 {
    public static void main(String[] args) {
        double nota1, nota2, nota3, peso1, peso2, peso3, mediaP;
        Scanner teclado = new Scanner(System.in);
        //ENTRADA DE DADOS:
        System.out.println("Informe o valor da primeira nota do aluno: ");
        nota1 = teclado.nextDouble();
        System.out.println("Informe o valor da segunda nota do aluno: ");
        nota2 = teclado.nextDouble();
        System.out.println("Informe o valor da terceira nota do aluno: ");
        nota3 = teclado.nextDouble();
        peso1 = 2;
        peso2 = 3;
        peso3 = 5;
        //SAÍDA DE DADOS:
        mediaP = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);
        System.out.println("RESULTADO: ("+nota1+" * "+peso1+" + "+nota2+" * "+peso2+ " + "+nota3+" * "+peso3+") / ("+peso1+" + "+peso2+" + "+peso3+" = "+mediaP);
        System.out.println("MÉDIA PONDERADA DAS NOTAS = "+mediaP);
        teclado.close();

    }
}
