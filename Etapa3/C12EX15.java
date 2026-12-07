//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C12EX15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] meses = new String[12];
        String temp;
        for (int aux = 0; aux < meses.length; aux++) {
            System.out.print("Informe um mês: ");
            meses[aux] = teclado.nextLine();
        }
        for (int aux = 0; aux < meses.length - 1; aux++) {
            for (int x = 0; x < meses.length - 1; x++)
                if (meses[x].compareToIgnoreCase(meses[x + 1]) > 0) {
                    temp = meses[x];
                    meses[x] = meses[x + 1];
                    meses[x + 1] = temp;
                }
        }
        for (int aux = 0; aux < meses.length; aux++){
            System.out.println(aux+" - "+meses[aux]);
            teclado.close();
        }


    }
}
