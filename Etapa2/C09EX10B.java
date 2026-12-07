package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX10B {
    public static void main(String[] args) {
        double serie = 0, num = 0,deno, soma;
        for (int aux = 1; aux <= 100; aux++){
            num = aux * 2;
            deno =aux * 3;
            serie += num / deno;


        }
        serie = 1+ Math.sqrt(serie);
        System.out.println("Resposta é = "+serie);


    }
}