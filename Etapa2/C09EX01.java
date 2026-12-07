package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX01 {
    public static void main(String[] args) {
        double serie = 0, num = 0, deno = 0;
        for (int aux = 1; aux <= 37; aux++) {
            num = (38 - aux) * ( 39-aux);

            deno = aux;
            serie += num / deno;


        }
        System.out.println("O resultado da Serie é  = " + serie);
    }
}