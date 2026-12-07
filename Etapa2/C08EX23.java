package Etapa2;
//Bernardo de Sousa Franco
public class C08EX23 {
    public static void main(String[] args) {
        int d1, d2, d3, d4, d5, d6 , cont = 0;
        for (int aux = 100000; aux <= 999999; aux++ ){
            d1 = aux / 100000;
            d2 = aux / 10000 % 10;
            d3 = aux / 1000 % 10;
            d4 = aux / 100 % 10;
            d5 = aux / 10 % 10;
            d6 = aux % 10;
            if (aux % 2 == 0 && aux % 4 == 0){
                if (d3 == d4 * 2){
                    if (d6 == d2 + d1){
                        if (d5 * d5 == 36){
                            if (d1 == d2 * 3){
                                cont++;
                                System.out.println("O número encontrado é = "+aux);

                            }
                        }
                    }
                }
            }
        }
        System.out.println("A quantidade de números encontrados é = "+cont);
    }
}
