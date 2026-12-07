//Autor: Bernardo de Sousa Franco
//Função: Calcular a conversão de temperaturas
package Etapa1;
import java.util.Scanner;
public class C05EX05 {
    public static void main(String[] args) {
        double celsius, kelvin, fahrenheit;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe a temperatura em celsius: ");
        celsius = teclado.nextDouble();
        kelvin = celsius + 273;
        fahrenheit = (9 * celsius + 160)/5;
        System.out.println("KELVIN = "+celsius+" + 273 = "+kelvin);
        System.out.println("FAHRENHEIT: = 9 * "+celsius+" + 160/5 = "+fahrenheit);
        teclado.close();


    }
}
