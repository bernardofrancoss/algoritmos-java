//Autor: Bernardo de Sousa Franco
//Função: Informar estado do time (C07ex04).
package Etapa1;
import java.util.Scanner;
public class C07EX04 {
    public static void main(String[] args) {
        String time;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Nome do time:");
        time = teclado.nextLine().toUpperCase();
        switch (time) {
            case "AMÉRICA": case "ATLÉTICO": case "CRUZEIRO": case "VILLA NOVA":
                System.out.println("Minas Gerais");
                break;
            case "BOTAFOGO": case "FLAMENGO": case "FLUMINENSE": case "VASCO":
                System.out.println("Rio de Janeiro");
                break;
            case "CORINTHIANS": case "PALMEIRAS": case "SANTOS": case "SÃO PAULO":
                System.out.println("São Paulo");
                break;
            default:
                System.out.println("Outros estados");
                break;
        }
        teclado.close();
    }
}