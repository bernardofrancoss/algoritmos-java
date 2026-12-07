package Etapa2;
//Autor: Bernardo de Sousa Franco;
import java.util.Scanner;
public class C09EX03 {
    public static void main(String[] args) {
        double serie = 0, num, deno ;
        int termos ;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe a quantidade de termos:");
        termos = teclado.nextInt();
        for (int aux = 1; aux <= termos; aux++) {
            num = 1 + Math.sqrt(aux * 4 );
            deno = aux * 3  ;
            serie += num / deno;


        }
        System.out.println("O resultado da Serie é  = " + serie);
    }
}
