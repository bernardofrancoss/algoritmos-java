package Etapa2;
//autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX26 {
    public static void main(String[] args) {
        for (int aux2 = 1; aux2 <= 10; aux2++) {
            for (int aux = 1; aux <= aux2; aux++)
                if (aux == aux2) {
                    System.out.print(" *");
                    System.out.println();
                }else {
                    System.out.print(" ");
                }

        }
        for (int aux2 = 10; aux2 >= 1; aux2--) {
            for (int aux = 1; aux <= aux2; aux++)
                if (aux == aux2) {
                    System.out.print(" *");
                    System.out.println();
                }else {
                    System.out.print(" ");
                }
        }
    }
}
