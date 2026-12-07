package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX22 {
    public static void main(String[] args) {
        int contDivisores = 0, numero;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe um número inteiro maior que zero: ");
        numero = teclado.nextInt();
        for (int aux = 1; aux <= numero; aux++) {
            if (numero % aux == 0) {
                contDivisores++;
            }
        }
        if (contDivisores == 2) {
            System.out.println("O número " + numero + " é primo.");
        } else {
            System.out.println("O número " + numero + " não é primo.");
        }
        teclado.close();


    }
}
