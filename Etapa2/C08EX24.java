package Etapa2;
//Bernardo de Sousa Franco
public class C08EX24{

    public static void main(String[] args) {
        double valorSerie = 0, soma = 0;
        for (int repet = 1; repet <= 99; repet+=2 ){
            soma += Math.pow(2,repet);
        }
        System.out.println("Valor serie = "+(1/3.0) * soma);
    }
}
