//Autor: Bernardo de Sousa Franco
//Função: Calcular pesos limites e testar a situação (Exibindo todos os valores).
package Etapa1;
import java.util.Scanner;
public class C06EX08 {
    public static void main(String[] args) {
        double altura, pesoAtual;
        String nome;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu nome completo:");
        nome = teclado.nextLine();
        System.out.println("Insira sua altura:");
        altura = teclado.nextDouble();
        System.out.println("Insira seu peso atual:");
        pesoAtual = teclado.nextDouble();
        System.out.printf("Peso Mínimo = %.2f\n", 20 * Math.pow(altura, 2));
        System.out.printf("Peso Máximo = %.2f\n", 25 * Math.pow(altura, 2));
        if (pesoAtual < 20 * Math.pow(altura, 2)) {
            System.out.println(nome + " você está abaixo do peso");
        } else
        if (pesoAtual <= 25 * Math.pow(altura, 2)) {
            System.out.println(nome + " você está no peso ideal");
        } else // pesoAtual > 25 * altura^2
            System.out.println(nome + " você está acima do peso");

        teclado.close();
    }
}