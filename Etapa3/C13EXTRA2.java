//Autor: Bernardo de Sousa Franco.
package Etapa3;

import java.util.Scanner;

public class C13EXTRA2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salarioBruto, impostoFinal;
        int dependentes;


        System.out.print("Informe o valor do salário bruto da pessoa: R$ ");
        salarioBruto = teclado.nextDouble();

        System.out.print("Informe a quantidade de dependentes: ");
        dependentes = teclado.nextInt();


        impostoFinal = calcularIRPF(salarioBruto, dependentes);


        if (impostoFinal == 0) {
            System.out.println("Imposto = Isento");
        } else {
            System.out.printf("Imposto = R$ %.2f\n", impostoFinal);
        }

        teclado.close();
    }


    static double calcularIRPF(double salario, int qtdDependentes) {
        double salarioBase, impostoCalculado = 0;


        salarioBase = salario - (qtdDependentes * 150.00);


        if (salarioBase <= 1000.00) {
            impostoCalculado = 0;
        }
        else if (salarioBase <= 5000.00) {
            impostoCalculado = salarioBase * 0.10;
        }
        else if (salarioBase <= 10000.00) {
            impostoCalculado = salarioBase * 0.15;
        }
        else {
            impostoCalculado = salarioBase * 0.20;
        }


        return impostoCalculado;
    }
}