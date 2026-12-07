package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C08EX18 {
    public static void main(String[] args) {
        int numero;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite um núemro de 1 a 9: ");
        numero = teclado.nextInt();
        for (int aux = 1; aux <= 9; aux++){
            int soma = aux * numero;
            System.out.println(aux+" * "+numero+" = "+soma);
            teclado.close();
        }
    }
}
