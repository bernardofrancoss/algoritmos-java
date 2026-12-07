package Etapa2;
//Autor: Bernardo de Sousa Franco
public class C09EX08 {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 20; aux++ ){
            num = (2 * aux + 1) * Math.sqrt(4 * aux +1);
            deno = Math.pow(5,aux);
            serie += num / deno;
        }
        resultado = Math.pow(serie,2);
        System.out.println("O resultado da Serie é  = "+resultado);
    }
}
