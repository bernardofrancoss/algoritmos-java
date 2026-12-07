//Autor: Bernardo de Sousa Franco
//Função: Calcular distancias
package Etapa1;
import java.util.Scanner;
public class C05EX04 {
    public static void main(String[] args) {
        Double x1, x2, y1, y2, distancia;
        Scanner teclado = new Scanner(System.in);
        //Entrada de Dados
        System.out.println("Informe o valor da cordenada X do Ponto 1: ");
        x1 = teclado.nextDouble();
        System.out.println("Informe o valor da cordenada Y do Ponto 1: ");
        y1 = teclado.nextDouble();
        System.out.println("Informe o valor da cordenada X do Ponto 2: ");
        x2 = teclado.nextDouble();
        System.out.println("Informe o valor da cordenada Y do Ponto 2: ");
        y2 = teclado.nextDouble();
        //Saída de dados
        distancia = Math.sqrt(Math.pow(x1 - x2,2) + Math.pow(y1 - y2,2));
        System.out.println("Distancia: √( ("+x1+" - "+x2+")² + ("+y1+ " − "+y2+")² ) = "+distancia+
                "\nDistancia = "+distancia);
        teclado.close();



    }
}
