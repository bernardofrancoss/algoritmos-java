package Etapa2;
//Bernardo de Sousa Franco
import java.util.Scanner;
public class C08EX16 {
    public static void main(String[] args) {
        int soma = 0, cont = 0;
        double media;
        for (int aux = 1000; aux <= 2000; aux++){
            if (aux % 2 == 0){

            }else{
                cont++;
                soma += aux;

            }
        }
        media = soma / cont;
        System.out.println("a media dos número impares é: "+media);


    }
}
