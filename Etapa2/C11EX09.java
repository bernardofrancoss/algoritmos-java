package Etapa2;
// Bernardo de Sousa Franco
import java.util.Scanner;

public class C11EX09 {
    public static void main(String[] args) {
        String nome = "", rf = "", nomeAntigoValid = "", nomeNovoValid = "", setorMaior = "";
        int ano = 0, setor = 0, rfNum = 0, maiorQnt = 0;
        int contGerencia = 0, contAdm = 0, contPesquisa = 0, contObras = 0;
        int contAdm2010 = 0, rfAntigoNum = 999999, rfNovoNum = 0;
        boolean invalido = false;

        Scanner teclado = new Scanner(System.in);

        System.out.print("Informe o nome do funcionário (FIM para encerrar): ");
        nome = teclado.nextLine();

        while (!nome.equalsIgnoreCase("FIM")) {

            System.out.print("Informe o RF do funcionário: ");
            rf = teclado.nextLine();

            invalido = false;

            if (rf.length() != 6) {
                invalido = true;
            }

            if (!invalido) {
                ano   = Integer.parseInt(rf.substring(0, 2));
                setor = Integer.parseInt(rf.substring(2, 3));
                rfNum = Integer.parseInt(rf);

                if (ano < 10 || ano > 14) {
                    invalido = true;
                }

                if (setor < 1 || setor > 4) {
                    invalido = true;
                }
            }

            if (invalido) {
                System.out.println(nome + " - REGISTRO INVÁLIDO");
            }

            if (!invalido) {
                if (setor == 1) {
                    contGerencia++;
                }
                if (setor == 2) {
                    contAdm++;
                }
                if (setor == 3) {
                    contPesquisa++;
                }
                if (setor == 4) {
                    contObras++;
                }

                if (ano == 10 && setor == 2) {
                    contAdm2010++;
                }

                if (rfNum < rfAntigoNum) {
                    rfAntigoNum = rfNum;
                    nomeAntigoValid = nome;
                }

                if (rfNum > rfNovoNum) {
                    rfNovoNum = rfNum;
                    nomeNovoValid = nome;
                }
            }

            System.out.print("Informe o nome do funcionário (FIM para encerrar): ");
            nome = teclado.nextLine();
        }

        maiorQnt = contGerencia;
        setorMaior = "Gerência";

        if (contAdm > maiorQnt) {
            maiorQnt = contAdm;
            setorMaior = "Administração";
        }

        if (contPesquisa > maiorQnt) {
            maiorQnt = contPesquisa;
            setorMaior = "Pesquisa";
        }

        if (contObras > maiorQnt) {
            maiorQnt = contObras;
            setorMaior = "Obras";
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Funcionários por setor:");
        System.out.println("  Gerência      = " + contGerencia);
        System.out.println("  Administração = " + contAdm);
        System.out.println("  Pesquisa      = " + contPesquisa);
        System.out.println("  Obras         = " + contObras);
        System.out.println("Entraram em 2010 na Administração = " + contAdm2010);
        System.out.println("Setor que tem mais funcionários = " + setorMaior);
        System.out.println("Funcionário mais antigo = " + nomeAntigoValid);
        System.out.println("Funcionário mais novo   = " + nomeNovoValid);

        teclado.close();
    }
}