package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX10C {
    public static void main(String[] args) {
        double serie = 0, num = 0,deno, soma;
        for (int aux = 1; aux <= 100; aux++){
            num = aux * 2 - 1;
            deno = aux *2;
            serie += num / deno;


        }
        serie = 1/3.0  * Math.pow(serie,2);
        System.out.println("Resposta é = "+serie);


    }
}