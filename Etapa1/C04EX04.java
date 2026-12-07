package Etapa1;
//Autor: Bernaardo de Sousa Franco
import javax.swing.JOptionPane;
public class
C04EX04 {
    public static void main(String[] args) {
        String sobrenome = JOptionPane.showInputDialog(null,
                "Qual seu sobrenome?",
                "aula Java",
                JOptionPane.QUESTION_MESSAGE);
        String nome = JOptionPane.showInputDialog(null,
                "Qual o seu nome?",
                "Aula java",
                JOptionPane.QUESTION_MESSAGE);
        String nomeMeio = JOptionPane.showInputDialog(null,
                "Qual o seu nome do meio?",
                "Aula java",
                JOptionPane.QUESTION_MESSAGE);
        String idadeStr = JOptionPane.showInputDialog(null,
                "Qual a sua idade?",
                "Aula java",
                JOptionPane.QUESTION_MESSAGE);
        int idade = Integer.valueOf(idadeStr);
        String mensagem = sobrenome + ", " + nome + " " + nomeMeio + "\n" +
                "Idade: " + idade + " anos.";
        JOptionPane.showMessageDialog(null,
                mensagem,
                "Resultado Final",
                JOptionPane.INFORMATION_MESSAGE);}




}
