//Autor : Bernardo de Sousa Franco
package Etapa1;
import java.util.Scanner;
public class C05EX12 {
    public static void main(String[] args) {
        int segundos, horas,minutos, segundos1;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o tempo de duração do evento em segundos: ");
        segundos = teclado.nextInt();
        horas = segundos / 3600;
        minutos = (segundos % 3600) /60;
        segundos1 = (segundos % 3600) % 60;
        System.out.println("segundos do evento = "+segundos+" = horas ="+horas+" minutos  = "+minutos+" Segundos = "+segundos1);
        teclado.close();

    }
}
