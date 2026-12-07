package Etapa2;
//Autor: Bernardo de Sousa Franco;
public class C09EX06 {
    public static void main(String[] args) {
        double serie = 0, num= 0, deno, resultado;

        for (int aux = 1; aux <= 20; aux++) {
            num++;
            deno =Math.sqrt(2 * aux);
            serie += (num / deno);


        }
        resultado =  10 + serie;
        System.out.println("O resultado da Serie é  = " + resultado);
    }
}

