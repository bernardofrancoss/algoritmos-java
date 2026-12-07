package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C11EX07 {
    public static void main(String[] args) {
        double temp, maior = -999, menor = 999, soma = 0, media;
        Scanner teclado = new Scanner(System.in);

        for (int i = 1; i <= 121; i++) {
            System.out.println("Informe a temperatura: ");
            temp = teclado.nextDouble();

            soma = soma + temp;

            if (temp > maior) {
                maior = temp;
            }
            if (temp < menor) {
                menor = temp;
            }
        }

        media = soma / 121;

        System.out.println("A menor temperatura foi = " + menor);
        System.out.println("A maior temperatura foi = " + maior);
        System.out.println("A média das temperaturas foi = " + media);

        teclado.close();
    }
}