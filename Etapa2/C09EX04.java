package Etapa2;
//Autor: Bernardo de Sousa Franco;
import java.util.Scanner;
public class C09EX04 {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        int termos ;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe a quantidade de termos:");
        termos = teclado.nextInt();
        for (int aux = 1; aux <= termos; aux++) {
            num = (4 * aux - 3) * (4 * aux -2) ;
            deno =(4 * aux - 1 ) * (aux * 4)  ;
            serie += num / deno;


        }
        resultado = Math.sqrt(serie);
        System.out.println("O resultado da Serie é  = " + resultado);
    }
}

