package Etapa2;
//Autor: Bernardo de Sousa Franco
import java.util.Scanner;

public class C08EX31 {
    public static void main(String[] args) {
        String nome, cargo, nomeMenor = "";
        double salario, somaAdmin = 0, menorSalario = -1;
        int totalEng, contAcimaMinimo = 0, contOutrosAcima5000 = 0, contAdmin = 0;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe a quantidade de engenheiros pesquisados: ");
        totalEng = teclado.nextInt();
        teclado.nextLine();

        for (int aux = 1; aux <= totalEng; aux++){
            System.out.println("Informe o nome do engenheiro: ");
            nome = teclado.nextLine();
            System.out.println("Informe o cargo (C, P, O, A ou X): ");
            cargo = teclado.nextLine();
            System.out.println("Informe o salário: ");
            salario = teclado.nextDouble();
            teclado.nextLine();

            //a) Verificando se está abaixo do salário mínimo
            if (cargo.equalsIgnoreCase("C") && salario < 2500){
                System.out.println(nome+" - ABAIXO DO SALÁRIO MÍNIMO");}
            else if (cargo.equalsIgnoreCase("P") && salario < 4650){
                System.out.println(nome+" - ABAIXO DO SALÁRIO MÍNIMO");}
            else if (cargo.equalsIgnoreCase("O") && salario < 3200){
                System.out.println(nome+" - ABAIXO DO SALÁRIO MÍNIMO");}
            else if (cargo.equalsIgnoreCase("A") && salario < 5100){
                System.out.println(nome+" - ABAIXO DO SALÁRIO MÍNIMO");}

            //b) Contando acima do mínimo (exceto X)
            if (cargo.equalsIgnoreCase("C") && salario >= 2500){
                contAcimaMinimo++;}
            else if (cargo.equalsIgnoreCase("P") && salario >= 4650){
                contAcimaMinimo++;}
            else if (cargo.equalsIgnoreCase("O") && salario >= 3200){
                contAcimaMinimo++;}
            else if (cargo.equalsIgnoreCase("A") && salario >= 5100){
                contAcimaMinimo++;}

            //c) Média dos administradores
            if (cargo.equalsIgnoreCase("A")){
                somaAdmin += salario;
                contAdmin++;}

            //d) Outros acima de 5000
            if (cargo.equalsIgnoreCase("X") && salario > 5000){
                contOutrosAcima5000++;}

            //e) Menor salário
            if (aux == 1 || salario < menorSalario){
                menorSalario = salario;
                nomeMenor = nome+" - "+cargo+" - R$"+salario;}
        }

        System.out.println("Média dos salários dos Administradores: R$"+(somaAdmin / contAdmin));
        System.out.println("Quantidade de salários acima do mínimo: "+contAcimaMinimo);
        System.out.println("Quantidade de engenheiros de cargo Outros acima de R$5000: "+contOutrosAcima5000);
        System.out.println("Nome, cargo e salário do engenheiro de menor salário: "+nomeMenor);

        teclado.close();
    }
}