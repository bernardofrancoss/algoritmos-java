package Etapa2;
//autor: Bernardo de Sousa Franco

import java.util.Scanner;

public class C08EX27 {
    public static void main(String[] args) {
        for (int rep = 1; rep <= 10; rep++) {
            for (int aux2 = 1; aux2 <= 128; aux2 *= 2) {
                for (int aux = 1; aux <= aux2; aux++)
                    System.out.print("*");
                System.out.println();

            }
            for (int aux2 = 64; aux2 >= 1; aux2 /= 2) {
                for (int aux = 1; aux <= aux2; aux++)
                    System.out.print("*");
                System.out.println();
            }
        }
    }
}
