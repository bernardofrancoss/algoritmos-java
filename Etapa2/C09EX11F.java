package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11F {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 100; aux++){
            num = (aux * 2 - 1)  * Math.pow(2, aux + 1 );
            deno = Math.pow(aux * 5 - 3 , 2);
            serie += num / deno;


        }resultado = 5 * Math.sqrt(serie);
        System.out.println("Resposta é = "+resultado);



    }
}