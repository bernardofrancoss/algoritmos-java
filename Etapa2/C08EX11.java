package Etapa2;
//Autor: Bernardo de Sousa Franco
import javax.swing.JOptionPane;

public class C08EX11 {
    public static void main(String[] args) {
        String nome, corOlhos, corCabelos, idadeStr, salarioStr, escolaridadeStr, nomeMaior = "";
        int idade, escolaridade, sexo, estadoCivil;
        double salario, maiorSalario = 0, menorSalarioH = 0, maiorSalarioH = 0;
        int contMulheresEspeciais = 0;

        for (int aux = 1; aux <= 50; aux++){
            nome = JOptionPane.showInputDialog(null,
                    "Qual o seu nome",
                    "Aula Java",
                    JOptionPane.QUESTION_MESSAGE);

            idadeStr = JOptionPane.showInputDialog(null,
                    "Qual a sua idade?",
                    "Aula Java",
                    JOptionPane.QUESTION_MESSAGE);
            idade = Integer.valueOf(idadeStr);

            String[] opcoesSexo = {"M", "F"};
            sexo = JOptionPane.showOptionDialog(null,
                    "Escolha o sexo",
                    "Aula Java",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    opcoesSexo, opcoesSexo[0]);

            String[] opcoesEstadoC = {"C", "S", "O"};
            estadoCivil = JOptionPane.showOptionDialog(null,
                    "Escolha o seu Estado Civil",
                    "Aula Java",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    opcoesEstadoC, opcoesEstadoC[0]);

            String[] opcoesOlhos = {"A", "C", "P", "O"};
            corOlhos = opcoesOlhos[JOptionPane.showOptionDialog(null,
                    "Escolha a cor dos olhos",
                    "Aula Java",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    opcoesOlhos, opcoesOlhos[0])];

            String[] opcoesCabelos = {"L", "P", "C", "R"};
            corCabelos = opcoesCabelos[JOptionPane.showOptionDialog(null,
                    "Escolha a cor dos cabelos",
                    "Aula Java",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    opcoesCabelos, opcoesCabelos[0])];

            salarioStr = JOptionPane.showInputDialog(null,
                    "Qual o seu salário?",
                    "Aula Java",
                    JOptionPane.QUESTION_MESSAGE);
            salario = Double.valueOf(salarioStr);

            String[] opcoesEscolaridade = {"1", "2", "3", "4"};
            escolaridadeStr = opcoesEscolaridade[JOptionPane.showOptionDialog(null,
                    "Escolha a escolaridade (1-Analfabeto, 2-Fund., 3-Médio, 4-Superior)",
                    "Aula Java",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null,
                    opcoesEscolaridade, opcoesEscolaridade[0])];
            escolaridade = Integer.valueOf(escolaridadeStr);

            //a) Contando mulheres loiras, olhos azuis, 18-25 anos, solteiras, salário > 10000, superior
            if (sexo == 1 && corCabelos.equals("L") && corOlhos.equals("A") &&
                    idade >= 18 && idade <= 25 && estadoCivil == 1 &&
                    salario > 10000 && escolaridade == 4){
                contMulheresEspeciais++;}

            //b) Maior salário
            if (aux == 1 || salario > maiorSalario){
                maiorSalario = salario;
                nomeMaior = nome;}

            //c) Maior e menor salário dos homens
            if (sexo == 0){
                if (aux == 1 || salario > maiorSalarioH){
                    maiorSalarioH = salario;}
                if (aux == 1 || salario < menorSalarioH){
                    menorSalarioH = salario;}
            }
        }

        JOptionPane.showMessageDialog(null,
                "a) Mulheres loiras, olhos azuis, 18-25 anos, solteiras, sal > 10000 e superior: " + contMulheresEspeciais +
                        "\nb) Nome da pessoa com maior salário: " + nomeMaior +
                        "\nc) Diferença entre maior e menor salário dos homens: R$" + (maiorSalarioH - menorSalarioH));
    }
}
