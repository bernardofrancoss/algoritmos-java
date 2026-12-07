package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX02 {
    public static void main(String[] args) {
        double serie = 0, num, deno;
        for (int aux = 1; aux <= 100; aux++) {
            num = aux;
            deno = Math.pow(aux,2) + (aux-1);
            serie += num / deno;


        }
        System.out.println("O resultado da Serie é  = " + serie);
    }
}
