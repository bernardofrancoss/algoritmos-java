package Etapa1;
// Autor: Bernardo de Sousa Franco
import java.util.Scanner;
public class C04EX02 {
    static void main(String[] args) {
        String nome, cpf, identidade, tituloEleitor, cnh, empresa;
        double salario;
        Scanner teclado = new Scanner(System.in);
        //Entrada de dados
        System.out.print("informe seu nome: ");
        nome = teclado.nextLine();
        System.out.println("informe seu cpf: ");
        cpf = teclado.nextLine();
        System.out.println("informe sua carteira de identidade");
        identidade = teclado.nextLine();
        System.out.println("informe seu titulo de eleitor: ");
        tituloEleitor = teclado.nextLine();
        System.out.println("informe sua cnh: ");
        cnh = teclado.nextLine();
        System.out.println("informe o nome da sua empresa: ");
        empresa = teclado.nextLine();
        System.out.println("informe o seu salario: ");
        salario = teclado.nextDouble();
        // Saída de dados
        System.out.println();
        System.out.println("FICHA FUNCIONAL DE: "+nome);
        System.out.println();
        System.out.println("Documentos");
        System.out.println("CPF..................: "+cpf);
        System.out.println("Carteira de Identidade............: "+identidade);
        System.out.println("Titulo de Eleitor..........: "+tituloEleitor);
        System.out.println("Carteira de motorista..........: "+cnh);
        System.out.println();
        System.out.println("empresa: "+empresa);
        System.out.println("salario: "+salario);
        teclado.close();






    }



}
