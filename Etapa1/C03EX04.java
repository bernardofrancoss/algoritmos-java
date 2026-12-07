package Etapa1;
// Autor Bernardo de Sousa Franco
// função: Calcular idade.
import java.util.Scanner;
public class C03EX04 {
    public static void main(String[] args) {
        String nome;
        int anoNasc, anoAtual, idade;
        Scanner teclado = new Scanner(System.in);
        // Entrada de Dados.
        System.out.println("digite seu nome: ");
        nome = teclado.nextLine();
        System.out.println("Digite o ano em que você nasceu: ");
        anoNasc = teclado.nextInt();
        System.out.println("digite o ano em que estamos: ");
        anoAtual = teclado.nextInt();
        // Saída de Dados.
        idade = anoAtual - anoNasc;
        System.out.println(nome+", você tem/terá "+idade+" anos em "+anoAtual);
        teclado.close();



    }

    }



