package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX21 {
    public static void main(String[] args) {
        double altura, imc;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe sua altura em metros: ");
        altura = teclado.nextDouble();

        System.out.println("Peso       IMC             Situação Corpórea");

        for (int aux = 60; aux <= 100; aux++){
            imc = aux / (altura * altura);

            if (imc < 20){
                System.out.println(aux+"          "+imc+"        ABAIXO DO PESO");}
            else if (imc <= 25){
                System.out.println(aux+"          "+imc+"        PESO IDEAL");}
            else {
                System.out.println(aux+"          "+imc+"        ACIMA DO PESO");}
        }

        teclado.close();
    }
}