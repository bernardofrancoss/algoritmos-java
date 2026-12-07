package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11D {
    public static void main(String[] args) {
        double serie = 0, num, deno;
        for (int aux = 1; aux <= 100; aux++){
            num = Math.pow(aux , 3);
            deno = Math.pow(10,aux - 1);
            serie += num / deno;


        }
        System.out.println("Resposta é = "+serie);



    }
}