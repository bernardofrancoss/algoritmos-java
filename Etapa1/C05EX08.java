//Autor: Bernardo de Sousa Franco
//Funçãao: Calcular o Valor do Raio.
package Etapa1;
import java.util.Scanner;
public class C05EX08 {
    public static void main(String[] args) {
        double s, angulo, raio;
        Scanner teclado = new Scanner(System.in);
        //ENTRADA DE DADOS:
        System.out.println("informe o valor da área de um setor circular: ");
        s = teclado.nextDouble();
        System.out.println("informe o valor do ângulo: ");
        angulo = teclado.nextDouble();
        //SAÍDA DE DADOS:
        raio = Math.sqrt((s * 360) / (angulo * 3.1416));
        System.out.println("resultado: "+s+" = ("+angulo+" × 3.1416 × R²) / 360 = "+raio);
        System.out.println("RAIO = "+raio);
        teclado.close();


    }
}
