package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX14 {
    static void main(String[] args) {
        String simbolo;
        int n;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 20: ");
        n = teclado.nextInt();
        teclado.nextLine();
        System.out.println("Informe um símbolo: ");
        simbolo = teclado.nextLine();
        System.out.println("____________");
        for (int aux2 = 1; aux2 <= n; aux2++) {
            for (int aux = 1; aux <= n; aux++)
                System.out.print(simbolo+" ");
            System.out.println();


        }
        teclado.close();

    }
}
