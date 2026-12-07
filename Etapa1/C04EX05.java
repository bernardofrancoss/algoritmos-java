package Etapa1;
// Autor: Bernardo de Sousa Franco
import javax.swing.JOptionPane;
import java.util.Scanner;
public class C04EX05 {
    public static void main(String[] args) {
        String nome, cpf, identidade, tituloEleitor, cnh, nomeEmpresa;
        double salario2;
        Scanner arquivo = new Scanner(
                C04EX05.class.getResourceAsStream("arquivo"));
                nome = arquivo.nextLine();
                cpf = arquivo.nextLine();
                identidade = arquivo.nextLine();
                tituloEleitor = arquivo.nextLine();
                cnh = arquivo.nextLine();
                nomeEmpresa = arquivo.nextLine();
                salario2 = arquivo.nextDouble();
                arquivo.close();
                String mensagem =
                "FICHA FUNCIONAL DE : "+nome+
                        "\nDocumento: "+
                        "\nCPF: ..................: "+cpf+
                        "\nCarteira de identidade: .................."+identidade+
                        "\nTitulo eleitor: .................. "+tituloEleitor+
                        "\nCarteira de Motorista: .................. "+cnh+
                        "\n"+"\nEmpresa: "+nomeEmpresa+
                        "\nSalario: R$" + String.format("%7.2f", salario2);
                JOptionPane.showMessageDialog(null,
                        mensagem,
                        "Aula JAva",
                        JOptionPane.INFORMATION_MESSAGE);
    }
}
