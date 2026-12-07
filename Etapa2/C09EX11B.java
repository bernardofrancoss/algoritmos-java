package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11B {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 100; aux++){
            num = aux * 3 - 2 ;
            deno = Math.sqrt(aux * 3 + 4);
            serie += num / deno;


        } resultado = 5/3.0 * serie;
        System.out.println("Resposta é = "+resultado);



    }
}