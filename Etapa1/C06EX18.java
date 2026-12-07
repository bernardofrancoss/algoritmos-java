//Autor: Bernardo de Sousa Franco
//Função: Calcular os Dígitos Verificadores de um CPF (Exercício Extra).
package Etapa1;
import java.util.Scanner;
public class C06EX18 {
    public static void main(String[] args) {
        long cpfBase, n1, n2, n3, n4, n5, n6, n7, n8, n9;
        long soma1, soma2, dv1, dv2;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite os 9 primeiros dígitos do CPF:");
        cpfBase = teclado.nextLong();
        n9 = cpfBase % 10;
        n8 = (cpfBase / 10) % 10;
        n7 = (cpfBase / 100) % 10;
        n6 = (cpfBase / 1000) % 10;
        n5 = (cpfBase / 10000) % 10;
        n4 = (cpfBase / 100000) % 10;
        n3 = (cpfBase / 1000000) % 10;
        n2 = (cpfBase / 10000000) % 10;
        n1 = (cpfBase / 100000000) % 10;
        soma1 = (n1*1) + (n2*2) + (n3*3) + (n4*4) + (n5*5) + (n6*6) + (n7*7) + (n8*8) + (n9*9);
        dv1 = soma1 % 11;
        if (dv1 == 10) dv1 = 0;
        soma2 = (n1*0) + (n2*1) + (n3*2) + (n4*3) + (n5*4) + (n6*5) + (n7*6) + (n8*7) + (n9*8) + (dv1*9);
        dv2 = soma2 % 11;
        if (dv2 == 10) dv2 = 0;
        System.out.println("Portanto, CPF+DV = " + cpfBase + "-" + dv1 + dv2);
        teclado.close();
    }
}
