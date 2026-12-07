//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX06 {
    public static void main() {
        Scanner teclado = new Scanner(System.in);
        String meses[] = new String[12];
        for (int aux = 0; aux < meses.length; aux++){
            System.out.print("Informe um mês: ");
            meses[aux] = teclado.nextLine();
        }
        for (int aux = meses.length-1; aux >= 0; aux--){
            System.out.println();
            System.out.println("mês: "+meses[aux]);

        }
        teclado.close();


    }
}
