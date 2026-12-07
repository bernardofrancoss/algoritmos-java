package Etapa2;
import java.util.Scanner;
//Bernardo de Sousa Franco
public class C10EX03 {
    public static void main(String[] args) {
        double valorA, valorR, resultadoS;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor do Ângulo: ");
        valorA = teclado.nextDouble();
        do {
            System.out.println("Informe o valor do raio: ");
            valorR = teclado.nextDouble();
            if (valorR!= -1){
                resultadoS = valorA * 3.1416 * Math.pow(valorR,2) / 360;
                System.out.println("O valor de S é = "+resultadoS);
            }

        }while (valorR!= -1);
        System.out.println("Programa finalizado");
        teclado.close();



    }

}
