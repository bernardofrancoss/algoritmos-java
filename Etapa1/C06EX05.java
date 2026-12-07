//Autor Bernardo de Sousa Franco
//Função: selecionar números que são dividos por 5 e 7.
package Etapa1;
import java.util.Scanner;
public class C06EX05 {
    public static void main(String[] args) {
        int numero;
        Scanner teclado = new Scanner(System.in);
        System.out.println("informe um número inteiro: ");
        numero = teclado.nextInt();
        if (numero % 5 == 0 && numero % 7 == 0){
            System.out.println("O número "+numero+" é divisílvel por 5 e 7 ao mesmo tempo. " );}
        else{
            System.out.println("O número "+numero+" não é divisivel por 5 e 7 ao mesmo tempo. ");}
        teclado.close();
    }
}
