//Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int [] numeros = new int[6];
        for (int aux = 0; aux < numeros.length; aux++){
            System.out.println("Informe um número inteiro: ");
            numeros[aux] = teclado.nextInt();
        }
        for (int aux = 0; aux < numeros.length; aux++){
            if (aux % 2 == 0){
                System.out.print(numeros[aux]+" ");
            }
        }
        for (int aux = 0; aux < numeros.length; aux++){
            if (aux % 2 !=0 ){
                System.out.print(numeros[aux]+" ");
            }
        }
        teclado.close();
    }

}
