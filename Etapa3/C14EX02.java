// Autor: Bernardo de Sousa Franco
// Sistema de Gestao de RH - Classe Principal

import java.util.Scanner;

public class C14EX02 {

    public static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;

        System.out.println("==========================================");
        System.out.println("   BEM-VINDO AO SISTEMA DE GESTAO DE RH  ");
        System.out.println("==========================================");

        while (opcao != 9) {
            System.out.println("\n------ MENU PRINCIPAL ------");
            System.out.println("1 - Analise de Matriculas de Funcionarios");
            System.out.println("2 - Calculo de Indice Salarial");
            System.out.println("3 - Relatorio de Filiais");
            System.out.println("4 - Pesquisa de Saude dos Funcionarios");
            System.out.println("5 - Consulta de Cracha do Funcionario");
            System.out.println("9 - Sair do Sistema");
            System.out.print(">>> Escolha uma opcao: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1: ClasseC08EX06.MetodoC08EX06(); break;
                case 2: ClasseC09EX09.MetodoC09EX09(); break;
                case 3: ClasseC10EX08.MetodoC10EX08(); break;
                case 4: ClasseC11EX10.MetodoC11EX10(); break;
                case 5: ClasseC12EX14.MetodoC12EX14(); break;
                case 9: break;
                default: System.out.println("OPCAO INVALIDA! Tente novamente."); break;
            }
        }

        System.out.println("\nSistema encerrado. Ate logo!");
        teclado.close();
    }
}