package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX12 {
    public static void main(String[] args) {
        double serie = 0, num, deno, pi;
        int sinal = 1;
        for (int aux = 1; aux <= 10000; aux++){
            num = 1.0;
            deno = aux*2 - 1;
            serie += sinal * (num / deno);
            sinal *= -1;
            // Sinal no inicio o inicio do sinal muda no final a mesma coisa


        }pi = 4 * ( serie);
        System.out.println("PI é  = "+pi);



    }
}