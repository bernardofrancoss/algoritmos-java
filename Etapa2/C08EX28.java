package Etapa2;
//Autor:Bernardo de Sousa Franco
public class C08EX28 {
    public static void main(String[] args) {
        int soma = 0, contTriangular = 0;
        double media = 0, resultado = 0;

        for (int aux = 1; aux <= 1000; aux++) {
            resultado = aux * (aux + 1) * (aux + 2);
            if (resultado > 1000){
                break;
            }
            soma += resultado;
            contTriangular++;
            System.out.println(resultado);
        }
        media = (double) soma / contTriangular;
        System.out.println("Media = " + media);
    }
}
