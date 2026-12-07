//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EX05 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double anguloGraus, anguloRadianos;
        double seno, cosseno, tangente;
        double arcoSeno, arcoCosseno, arcoTangente;

        System.out.print("Informe o valor de um ângulo em graus: ");
        anguloGraus = teclado.nextDouble();


        anguloRadianos = Math.toRadians(anguloGraus);


        seno = Math.sin(anguloRadianos);
        cosseno = Math.cos(anguloRadianos);
        tangente = Math.tan(anguloRadianos);


        arcoSeno = 1 / seno;
        arcoCosseno = 1 / cosseno;
        arcoTangente = cosseno / seno; // ou 1 / tangente


        System.out.printf("\n=== Resultados para %.2f° ===\n", anguloGraus);
        System.out.printf("Seno: %.4f\n", seno);
        System.out.printf("Cosseno: %.4f\n", cosseno);
        System.out.printf("Tangente: %.4f\n", tangente);
        System.out.printf("Arco Seno (1/seno): %.4f\n", arcoSeno);
        System.out.printf("Arco Cosseno (1/cosseno): %.4f\n", arcoCosseno);
        System.out.printf("Arco Tangente (cosseno/seno): %.4f\n", arcoTangente);

        teclado.close();
    }
}