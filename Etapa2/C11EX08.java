package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C11EX08 {
    public static void main(String[] args) {
        String nome, nomeNovo = "", nomeAntigo = "";
        int idade, idadeMenor = 999, idadeMaior = 0;
        Scanner teclado = new Scanner(System.in);

        do {
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();

            if (!nome.equalsIgnoreCase("PARAR")) {
                System.out.println("Informe sua idade: ");
                idade = teclado.nextInt();
                teclado.nextLine();


                if (idade > idadeMaior) {
                    idadeMaior = idade;
                    nomeAntigo = nome;
                }


                if (idadeMenor == 0 || idade < idadeMenor) {
                    idadeMenor = idade;
                    nomeNovo = nome;
                }
            }
        } while (!nome.equalsIgnoreCase("PARAR"));

        System.out.println("Funcionário mais antigo = " + nomeAntigo);
        System.out.println("Funcionário mais novo = " + nomeNovo);

        teclado.close();
    }
}