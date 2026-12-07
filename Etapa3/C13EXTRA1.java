//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EXTRA1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salarioBruto, salarioBase, imposto = 0;
        int dependentes;


        System.out.print("Informe o valor do salário bruto da pessoa: R$ ");
        salarioBruto = teclado.nextDouble();

        System.out.print("Informe a quantidade de dependentes: ");
        dependentes = teclado.nextInt();


        salarioBase = salarioBruto - (dependentes * 150.00);


        if (salarioBase <= 1000.00) {
            imposto = 0; // Isento
        }
        else if (salarioBase <= 5000.00) {
            imposto = salarioBase * 0.10;
        }
        else if (salarioBase <= 10000.00) {
            imposto = salarioBase * 0.15;
        }
        else {
            imposto = salarioBase * 0.20;
        }


        if (imposto == 0) {
            System.out.println("Imposto = Isento");
        } else {
            System.out.printf("Imposto = R$ %.2f\n", imposto);
        }

        teclado.close();
    }
}