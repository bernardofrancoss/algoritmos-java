//Autor: Bernardo de Sousa Franco
//Função: Classifica o estado corporal pelo IMC
package Etapa1;
import java.util.Scanner;
public class C06EX04 {
    public static void main(String[] args) {
        double peso, altura, imc;
        String nome;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu Nome Completo: ");
        nome = teclado.nextLine();
        System.out.println("Informe seu peso: ");
        peso = teclado.nextDouble();
        System.out.println("Informe sua altura: ");
        altura = teclado.nextDouble();
        imc = peso / Math.pow(altura,2);
        if (imc < 18){
            System.out.printf("%s seu imc é = %.0f você está desnutrido.",nome, imc);}
        else{if(imc < 20)
                System.out.printf("%s seu imc é = %.0f você está abaixo do peso.",nome, imc);
        else if (imc <= 25)
                System.out.printf("%s seu imc é = %.0f você está no peso ideal,parabens!",nome, imc);
            else if (imc <= 27)
                    System.out.printf("%s seu imc é = %.0f você está acima do peso.",nome, imc);
                else  System.out.printf("%s seu imc é = %.0f você está em estado de obesidade.",nome, imc);

        }


    }

}
