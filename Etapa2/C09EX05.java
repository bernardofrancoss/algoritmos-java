package Etapa2;
//Autor: Bernardo de Sousa Franco;
import java.util.Scanner;
public class C09EX05 {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        int termos ;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe a quantidade de termos:");
        termos = teclado.nextInt();
        for (int aux = 1; aux <= termos; aux++) {
            num = (2 * aux - 2 ) + (3 * aux ) ;
            deno =(6 * aux + 1 );
            serie +=  (num / deno);


        }
        resultado =  5 * serie;
        System.out.println("O resultado da Serie é  = " + resultado);
    }
}
