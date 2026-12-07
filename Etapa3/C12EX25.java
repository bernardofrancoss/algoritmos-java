//Autor: Bernardo de Sousa Franco.
package Etapa3;

public class C12EX25 {
    public static void main(String[] args) {
        String frase = "EU-SOU-FLAMENGUISTA-DOENTE";
        String palavras[] = frase.split("-");
        for (int aux = 0; aux< palavras.length; aux++){
            System.out.println(palavras[aux]);
        }
    }
}
