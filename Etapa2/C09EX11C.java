package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX11C {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 100; aux++){
            num = (aux * 2 + 1) * (Math.sqrt(aux * 4 + 1));
            deno = Math.pow(5 , aux);
            serie += num / deno;


        } resultado = Math.pow(serie , 2);
        System.out.println("Resposta é = "+resultado);



    }
}