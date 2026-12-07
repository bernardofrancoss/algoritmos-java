//Bernardo de Sousa Franco
// Função: Extrair partes do código de funcionário e calcular DV
package Etapa1;
import javax.swing.JOptionPane;
public class C07EX08 {
    public static void main(String[] args) {
        String codigoStr;
        long codigo, aa, bbb, cc, dv;
        // ENTRADA DE DADOS:
        codigoStr = JOptionPane.showInputDialog(null,
                "Informe o código do funcionário:",
                "Questão B",
                JOptionPane.QUESTION_MESSAGE);
        codigo = Long.valueOf(codigoStr);
        // CÁLCULO:
        aa  = codigo / 100000;
        bbb = codigo / 100 % 1000;
        cc  = codigo % 100;
        dv = (aa * 2 + bbb * 3 + cc * 5) % 7;
        // SAÍDA DE DADOS:
        JOptionPane.showMessageDialog(null,
                "Departamento: " + aa +
                        "\nMatrícula: " + bbb +
                        "\nSequencial: " + cc +
                        "\nDígito Verificador: " + dv,
                "Questão B",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
// ENTRADA DE DADOS:
//        System.out.print("Informe o código do funcionário: ");
//        codigoStr = teclado.next();
//        codigo = Long.valueOf(codigoStr);