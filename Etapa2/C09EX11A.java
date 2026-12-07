package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11A {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 100; aux++){
            num = aux + ( aux * 7 - 7 + 1);
            deno = Math.pow(4 , aux - 1 );
            serie += num / deno;


        }resultado = Math.cbrt(serie);
        System.out.println("Resposta é = "+resultado);



    }
}