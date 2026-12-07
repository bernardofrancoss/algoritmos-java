//Autor: Bernardo de Sousa Franco
//Função: Calcular média inteira e conceito (C07ex02).
package Etapa1;
import java.util.Scanner;
public class C07EX02 {
    public static void main(String[] args) {
        int n1, n2, n3, media;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Notas:");
        n1 = teclado.nextInt();
        n2 = teclado.nextInt();
        n3 = teclado.nextInt();
        media = (n1 + n2 + n3) / 3;
        switch (media) {
            case 9: case 10:
                System.out.println("Nota Final = " + media + " - Conceito A");
                break;
            case 8:
                System.out.println("Nota Final = " + media + " - Conceito B");
                break;
            case 7:
                System.out.println("Nota Final = " + media + " - Conceito C");
                break;
            case 5: case 6:
                System.out.println("Nota Final = " + media + " - Conceito D");
                break;
            default:
                System.out.println("Nota Final = " + media + " - Conceito E");
                break;
        }
        teclado.close();
    }
}
