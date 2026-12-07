package Etapa2;
//Bernardo de Sousa Franco
public class C08EX17 {
    public static void main(String[] args) {
        double fx;
        for (int aux = 3; aux <= 12; aux++){
            fx = Math.sqrt(Math.pow(aux,2) - 3);
            System.out.println("F("+aux+") = "+fx);
        }
    }
}
