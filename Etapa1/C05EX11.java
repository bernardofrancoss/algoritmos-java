//Autor: Bernardo de Sousa Franco
//Função:Decompor Cheques Bancarios.
package Etapa1;
import java.util.Scanner;
public class C05EX11 {
    public static void main(String[] args) {
        int numeroCheque, banco,agencia, sequencial;
        Scanner teclado = new Scanner(System.in);
        //SAÍDA DE DADOS:
        System.out.println("informe seu cheque bancario de 9 dígitos: ");
        numeroCheque = teclado.nextInt();
        banco = (numeroCheque / 1000) / 1000;
        agencia = numeroCheque / 1000 % 1000;
        sequencial = numeroCheque % 1000;
        //ENTRADA DE DADOS:
        System.out.println("NÚMERO DO CHEQUE = "+numeroCheque+
                "\nBANCO: "+banco+
                "\nAGÊNCIA: "+agencia+
                "\nSEQUENCIAL: "+sequencial);
        teclado.close();

    }
}
