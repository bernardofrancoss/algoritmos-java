package Etapa1;
import java.util.Scanner;
// Autor: Bernardo de Sousa Franco
public class C05EX02 {
    public static void main(String[] args) {
        Double raio, area, volume;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor do Raio: ");
        raio = teclado.nextDouble();
        area =   4 * 3.1416 * Math.pow(raio,3);
        volume = 4/3.0 * 3.1416 * Math.pow(raio,3);
        System.out.println("Area = "+area+
                "\nVolume = "+volume);

    }

}
