package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX13 {
    public static void main(String[] args) {
        double serie = 0, num = 1, deno, pi;
        int sinal = 1;
        for (int aux = 1; aux <= 10; aux++){
            num *= aux;
            deno = Math.pow(2,aux) - 1;
            serie += sinal * (num / deno);
            sinal *= -1;
            // Sinal no inicio o inicio do sinal muda no final a mesma coisa


        }pi = serie;
        System.out.println("PI é  = "+pi);



    }
}