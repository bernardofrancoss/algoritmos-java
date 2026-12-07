//Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];
        int[] vetInventido = new int [numeros.length];
        int cont = 0;
        for (int aux = 0; aux < numeros.length; aux++){
            System.out.println("Informe um número inteiro: ");
            numeros[aux] = teclado.nextInt();
        }
        for (int aux = numeros.length -1 ; aux >= 0; aux--){
            vetInventido[cont] = numeros[aux];
            cont++;
        }
        System.out.println("números informados invertidos: ");
        for (int aux = 0; aux < numeros.length; aux++){
            System.out.println(vetInventido[aux]);
        }
        teclado.close();

    }
}
