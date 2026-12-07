//Autor: Bernardo de Sousa Franco
//Função: calcular a participação de lucros dos funcionarios
package Etapa1;
import java.util.Scanner;
public class C06EX07 {
    public static void main(String[] args) {
        double plBruto, plLiquido, impostoRenda, salario, valorFixo, percentual;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o salario do seu empregado :");
        salario = teclado.nextDouble();
        if (salario <= 300) {
            percentual = 0.70;
            valorFixo = 500;
        }
        else if (salario <= 1000) {
            percentual = 0.50;
            valorFixo = 200;
        }
        else {
            percentual = 0.30;
            valorFixo = 0;
        }
        plBruto = valorFixo + (salario * percentual);
        impostoRenda = plBruto * 0.25;
        plLiquido = plBruto - impostoRenda;
        System.out.printf("PL Líquido a receber : R$ %.2f\n", plLiquido);
        teclado.close();
    }
}


















