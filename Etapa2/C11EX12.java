package Etapa2;
// Bernardo de Sousa Franco
import java.util.Scanner;

public class C11EX12 {
    public static void main(String[] args) {
        int numero = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.print("Informe um número entre 1 e 9: ");
        numero = teclado.nextInt();

        for (int aux = 1; aux <= numero; aux++) {
            for (int aux2 = 1; aux2 <= aux; aux2++) {
                System.out.print(aux2);
            }
            for (int aux3 = aux; aux3 >= 1; aux3--) {
                System.out.print(aux3);
            }
            System.out.println();
        }

        teclado.close();
    }
}