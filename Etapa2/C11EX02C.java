package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;

//Bernardo de Sousa Franco
public class C11EX02C {
    public static void main(String[] args) {
        String nomeCliente, nomeMenor = " ";
        int contBronze = 0, contPrata = 0, contOuro = 0;
        double mediaBronze, soma = 0, valorAp, somaAp = 0, somaBronze = 0, valorMenor = 0;
        Scanner teclado = new Scanner(System.in);


        do {
            System.out.println("Informe o nome do cliente, ou X para Finalizar : ");
            nomeCliente = teclado.nextLine();
            if (!nomeCliente.equalsIgnoreCase("X")){
                System.out.println("Informe o valor aplicado do cliente: ");
                valorAp = teclado.nextDouble();
                teclado.nextLine();
                somaAp += valorAp;
                if (valorAp <= 1000) {
                    contBronze++;
                    somaBronze += valorAp;
                    System.out.println("O cliente " + nomeCliente + " tem a classificação BRONZE");
                }else if (valorAp <= 5000) {
                    contPrata++;
                    System.out.println("O cliente " + nomeCliente + " tem a classificação PRATA");
                }else {
                    contOuro++;
                    System.out.println("O cliente " + nomeCliente + " tem a classificação OURO");
                }if (valorMenor == -1 || valorAp < valorMenor) {
                    valorMenor = valorAp;
                    nomeMenor = nomeCliente;
                }
            }

        }while (!nomeCliente.equalsIgnoreCase("X"));
        mediaBronze = somaBronze / contBronze;
        System.out.println(" ");
        // B)
        System.out.println("A quantidade de clientes bronze é = " + contBronze);
        System.out.println("A quantidade de clientes prata é = " + contPrata);
        System.out.println("A quantidade de clientes ouro é = " + contOuro);
        System.out.println("_____________________________________________________________________");
        // C)
        System.out.printf("A média dos valores aplicados dos clientes Bronze é = %.2f%n", mediaBronze);
        System.out.println("_____________________________________________________________________");
        // D)
        System.out.printf("O volume total de aplicações é = %.2f%n", somaAp);
        System.out.println("_____________________________________________________________________");
        // E)
        System.out.println("O nome do cliente que fez a menor aplicação é: " + nomeMenor);
        System.out.println("Fim do Programa.");
        teclado.close();

    }
}
