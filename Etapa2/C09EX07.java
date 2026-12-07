package Etapa2;
//Autor: Bernardo de Sousa Franco
public class C09EX07 {
    public static void main(String[] args) {
        double serie = 0, num, deno, resultado;
        for (int aux = 1; aux <= 6; aux++ ){
            num = (2 * aux - 2) + (3 * aux);
            deno = 6 * aux +1 ;
            serie += num / deno;
        }
        resultado = serie;
        System.out.println("O resultado da Serie é  = "+resultado);
    }
}
