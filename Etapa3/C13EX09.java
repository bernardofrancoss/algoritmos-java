//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX09 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String frase, fraseFormatada = "";

        System.out.print("Informe uma frase curta: ");
        frase = teclado.nextLine().trim(); // .trim() limpa espaços vazios invisíveis nas pontas


        String[] palavras = frase.split(" ");


        for (int aux = 0; aux < palavras.length; aux++) {
            String palavraAtual = palavras[aux];


            if (!palavraAtual.isEmpty()) {

                String primeiraLetra = palavraAtual.substring(0, 1).toUpperCase();


                String restantePalavra = palavraAtual.substring(1).toLowerCase();


                fraseFormatada += primeiraLetra + restantePalavra + " ";
            }
        }


        System.out.println("=> " + fraseFormatada.trim());

        teclado.close();
    }
}