package Etapa2;

//Autor: Bernardo de Sousa Franco

public class C08EX19 {
    public static void main(String[] args) {
        long termo, soma = 0;
        for (int aux = 1; aux <= 100; aux++){
            termo = aux * aux;
            System.out.println(termo);
            soma += termo;
        }
        System.out.println("A soma dos 100 primeiros termos é: "+soma);

    }

}
