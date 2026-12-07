//Autor: Bernardo de Sousa Franco
//Função: Calcular prêmio de loteria esportiva (C07ex01).
package Etapa1;
import java.util.Scanner;
public class C07EX01 {
    public static void main(String[] args) {
        String nome;
        int acertos;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Nome:");
        nome = teclado.nextLine();
        System.out.println("Acertos:");
        acertos = teclado.nextInt();
        switch (acertos) {
            case 0: case 1: case 2: case 3: case 4: case 5:
                System.out.println(nome +",você não ganhou nenhum premio");
                break;
            case 6: case 7: case 8: case 9: case 10:
                System.out.println(nome + ", seu prêmio: Outro cartão");
                break;
            case 11:
                System.out.println(nome + ", seu prêmio: R$ 100,00");
                break;
            case 12:
                System.out.println(nome + ", seu prêmio: R$ 1.000,00");
                break;
            case 13:
                System.out.println(nome + ", seu prêmio: R$ 50.000,00");
                break;
            default:
                System.out.println("Quantidade de acertos inválida.");
                break;
        }
        teclado.close();
    }
}
