package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX10F {
    public static void main(String[] args) {
        double serie = 0, num = 0,deno;
        for (int aux = 1; aux <= 100; aux++){
            num = Math.pow(aux,2);
            deno = Math.pow(aux * 2 ,2);
            serie += num / deno;


        }
        System.out.println("Resposta é = "+serie);



    }
}