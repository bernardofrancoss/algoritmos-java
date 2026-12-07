package Etapa2;
//Autor: Bernardo de Sousa Franco

import java.util.Scanner;

public class C09EX09 {
    public static void main(String[] args) {
        int termos;
        double serie = 0, nun, deno, resultado;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o número de termos: ");
        termos = teclado.nextInt();
        for (int aux = 1; aux <= termos; aux++) {
            nun = Math.pow(3, aux + 1);
            deno = (aux + 9) * Math.sqrt(Math.pow(aux, 4));
            serie += nun / deno;
        }
        resultado = 100 - Math.pow(serie,3);
                System.out.println("O resultado da Serie é  = " + resultado);
    }
}
