//Autor: Bernardo de Sousa Franco
//Função: Classificar participação em crime (C07ex05).
package Etapa1;
import java.util.Scanner;
public class C07EX05 {
    public static void main(String[] args) {
        int cont = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Responda true ou false:");
        System.out.print("Telefonou para a vítima? "); if (teclado.nextBoolean()) cont++;
        System.out.print("Esteve no local do crime? "); if (teclado.nextBoolean()) cont++;
        System.out.print("Mora perto da vítima? "); if (teclado.nextBoolean()) cont++;
        System.out.print("Devia para a vítima? "); if (teclado.nextBoolean()) cont++;
        System.out.print("Já trabalhou com a vítima? "); if (teclado.nextBoolean()) cont++;
        switch (cont) {
            case 2:
                System.out.println("Classificação: Suspeita");
                break;
            case 3: case 4:
                System.out.println("Classificação: Cúmplice");
                break;
            case 5:
                System.out.println("Classificação: Assassino");
                break;
            default:
                System.out.println("Classificação: Inocente");
                break;
        }
        teclado.close();
    }
}
