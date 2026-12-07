package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11E {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 100; aux++){
            num = Math.pow(aux ,2) * Math.sqrt(aux * 2 + 3);
            deno = Math.pow(aux + 1 , aux);
            serie += num / deno;


        }resultado = 2/3.0 * serie;
        System.out.println("Resposta é = "+resultado);



    }
}