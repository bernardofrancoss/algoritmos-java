//Autor Bernardo de Sousa Franco
//Função: Calcular o salario com base em vendas de funcionarios.
package Etapa1;
import java.util.Scanner;
public class C06EX03 {
    public static void main(String[] args) {
        double valorVendasMensal, salario, valorFixo;
        String nome;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Colaborador informe seu nome completa :");
        nome = teclado.nextLine();
        System.out.println("Insira o valor das vendas feitas este mês: ");
        valorVendasMensal = teclado.nextDouble();
        valorFixo = 240;
        if (valorVendasMensal <= 1000) {
            salario = 0 + valorFixo;
        }
        else {
            if (valorVendasMensal <= 10000)
                salario = valorFixo + (0.1 * valorVendasMensal);
            else // > 10.000
                salario = valorFixo + 1000;
        }
        System.out.println(nome+" você vendeu este mês um total de R$"+valorVendasMensal+" em mercadorias.");
        System.out.printf( "seu salario este mês foi de = R$%.2f" , salario);
        teclado.close();
    }
}
