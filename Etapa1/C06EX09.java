//Autor: Bernardo de Sousa Franco
//Função: Calcular o peso ideal baseado no sexo e altura (C06ex09).
package Etapa1;
import java.util.Scanner;
public class C06EX09 {
    public static void main(String[] args) {
        double altura;
        String sexo;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu sexo (M/F):");
        sexo = teclado.nextLine();
        System.out.println("Insira sua altura:");
        altura = teclado.nextDouble();
        if (sexo.equalsIgnoreCase("M")) {
            System.out.printf("Peso Ideal Masculino = %.3f\n", (72.7 * altura) - 58);
        } else {
            if (sexo.equalsIgnoreCase("F")) {
                System.out.printf("Peso Ideal Feminino = %.3f\n", (62.1 * altura) - 44.7);
            } else // Caso o usuário digite algo que não seja M ou F
                System.out.println("Sexo inválido!");
        }

        teclado.close();
    }
}