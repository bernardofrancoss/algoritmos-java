package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX15 {
    public static void main(String[] args) {
        String nome, cargo, cargoMaior = " ", nomeMaior = " ";
        double salario, somasalario18 = 0,maiorSalario = 0;
        int idade,cont1 = 0;
        Scanner arquivo = new Scanner(
                C08EX15.class.getResourceAsStream("arquivo.txt"));
        for (int aux = 1; aux <= 7; aux++){
            nome = arquivo.nextLine();
            cargo = arquivo.nextLine();
            salario = arquivo.nextDouble();
            idade = arquivo.nextInt();
            arquivo.nextLine();

            if (salario > 10000 & idade > 50){
                System.out.println(nome+" é um funcionario Senior");
                System.out.println();
            }
            if (idade <= 18){
                cont1++;
                somasalario18 += salario;
            }
            if (salario > maiorSalario){
                maiorSalario = salario;
                nomeMaior = nome;
                cargoMaior = cargo;
            }



        }
        double media = somasalario18 / cont1;

        System.out.printf("A média dos salários dos funcionários com até 18 anos = %.2f%n\n",media);

        System.out.println("O nome e o cargo do funcionário que tem o maior salário = "+nomeMaior+"-"+cargoMaior);
        arquivo.close();


    }
}
