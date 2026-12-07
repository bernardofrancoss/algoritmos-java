//Autor: Bernardo de Sousa Franco
//Função: Calcular o valor a ser retido do imposto de renda.
package Etapa1;
import java.util.Scanner;
public class C05EX03 {
    public static void main(String[] args) {
       Double salario, nDependentes, liquido, impostoRenda;
       Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu salário: ");
        salario = teclado.nextDouble();
        System.out.println("Informe o número de Dependentes: ");
        nDependentes = teclado.nextDouble();
        liquido = salario - (nDependentes * 60);
        impostoRenda = liquido * 15.0/100;
        System.out.println("Líquido = "+liquido+
                "\nImposto de renda = "+impostoRenda);
        teclado.close();





    }
}
