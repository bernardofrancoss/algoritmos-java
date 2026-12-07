//Bernardo de Sousa Franco
//Função: Decompor números inteiros
package Etapa1;
import java.util.Scanner;
public class C05EX10 {
    public static void main(String[] args) {
        int d1, d2, d3, d4, d5, numero;
        Scanner teclado = new Scanner(System.in);
        //ENTRADA DE DADOS:
        System.out.println("Infome um número de 5 digitos inteiro: ");
        numero = teclado.nextInt();
        d1 = numero / 10000;
        d2 = numero % 10000 / 1000;
        d3 = numero / 100 % 10;
        d4 = numero % 100 /10;
        d5 = numero % 10;
        //SAÍDA DE DADOS:
        System.out.println("DECOMPOSIÇÃO DO NÚMERO: "+numero+" = "+"" +
                "\n"+d1+
                "\n"+d2+
                "\n"+d3+
                "\n"+d4);

        teclado.close();


    }
}
