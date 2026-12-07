//Autor:  Bernardo de Sousa Franco
//Função: Calcular multa com base na quantidade de poluentes emitidos.
package Etapa1;
import java.util.Scanner;
public class C06EX02 {
    public static void main(String[] args) {
        double numeroP, valorM;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o número de poluentes emtidos pela sua empresa este mês: ");
        numeroP = teclado.nextDouble();
        if (numeroP <= 1500)
            valorM = 0;
        else
            if (numeroP <= 3500)
                valorM = 3000;

            else// numeroP > 3500
                valorM = 5000 * numeroP;
        System.out.printf("Sua empresa emitiu %.2f poluentes. Valor da multa: R$ %.2f%n", numeroP, valorM);








    }

}
