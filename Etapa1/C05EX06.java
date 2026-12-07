//Autor: Bernardo de Sousa Franco
//Função: Calcular distância.
package Etapa1;
import java.util.Scanner;
public class C05EX06 {
    public static void main(String[] args) {
        double retaA, retaB, retaC, cordenadaX, cordenadaY, r, distancia;
        //ENTRADA DE DADOS:
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o valor da reta A: ");
        retaA = teclado.nextDouble();
        System.out.println("Informe o valor da reta B: ");
        retaB = teclado.nextDouble();
        System.out.println("Informe o valor da reta C: ");
        retaC = teclado.nextDouble();
        System.out.println(" Informe o valor da cordenada X: ");
        cordenadaX = teclado.nextDouble();
        System.out.println(" Informe o valor da cordenada Y: ");
        cordenadaY = teclado.nextDouble();
        //SAÍDA DE DADOS:
        r = retaA * cordenadaX + retaB * cordenadaY + retaC;
        distancia = (retaA * cordenadaX + retaB * cordenadaY + retaC)/Math.sqrt(Math.pow(retaA,2) + Math.pow(retaB,2));
        System.out.println("RETA = "+retaA+" * "+cordenadaX+" + "+retaB+" * "+cordenadaY+" + "+retaC+" = "+r);
        System.out.println("DISTâNCIA = ("+retaA+" * "+cordenadaX+" + "+retaB+" * "+cordenadaY+" + "+retaC+")/√"+retaA+"² + "+retaB+"² = "+distancia);
        teclado.close();

    }
}
