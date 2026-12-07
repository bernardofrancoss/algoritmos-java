package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C11EX04B {
    public static void main(String[] args) {
        String nome, nomeMaior = " ", sexo;
        int idade, idadeTotal = 0, idadeMaior = 0, contIdade = 0, contMulher = 0, qntdPontos, mediaIdade;
        double valorMulta, multaTotal = 0, percentualH, contHomens = 0, cont1 = 0 ;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();
            if (!nome.equalsIgnoreCase("X")){
                System.out.println("Informe sua idade: ");
                idade = teclado.nextInt();
                teclado.nextLine();

                System.out.println("Informe seu sexo (M)masculino (F)feminino: ");
                sexo = teclado.nextLine();

                System.out.println("Informe a quantidade de pontos perdidos nas carteira: ");
                qntdPontos = teclado.nextInt();

                System.out.println("Informe o valor da Multa: ");
                valorMulta = teclado.nextDouble();
                teclado.nextLine();

                cont1++;
                contIdade++;
                idadeTotal += idade;
                multaTotal += valorMulta;


                if (sexo.equalsIgnoreCase("M")){
                    contHomens++;
                }


                if(sexo.equalsIgnoreCase("F") && qntdPontos == 7){
                    contMulher++;
                }

                if (idade > idadeMaior){
                    idadeMaior = idade;
                    nomeMaior = nome;
                }
            }

        }while (!nome.equalsIgnoreCase("X"));

        mediaIdade = idadeTotal / contIdade;


        percentualH = (contHomens / cont1) * 5;

        //A)
        System.out.println("A idade media dos condutores é = "+mediaIdade);
        //B)
        System.out.println("O valor total das multas aplicadas é = "+multaTotal);
        //C)
        System.out.println("O percentual de homens multados é = " + percentualH + "%");
        //D)
        System.out.println("A quantidade de mulheres que perderam 7 pontos na carteira é = "+contMulher);
        //E)
        System.out.println(" " + nomeMaior + " é a pessoa mais velha com " + idadeMaior + " anos de idade");

        teclado.close();
    }
}
