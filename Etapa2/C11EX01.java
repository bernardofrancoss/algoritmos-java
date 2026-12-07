package Etapa2;
import java.util.Scanner;
//Bernardo de Sousa Franco
public class C11EX01 {
    public static void main(String[] args) {
        int x, cont = 0;
        double media , f, soma = 0;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor de X: ");
        x = teclado.nextInt();
        for (int aux = 1; aux <= x; aux+=2){
            cont++;
            f = Math.pow(aux,2) + (4 * aux -2 ) / 5.0;
            soma += f;
            System.out.println("F("+aux+") = "+f);

        }
        media = soma/cont;
        System.out.println("A media de F(X) é = "+media);
        teclado.close();
    }
}
