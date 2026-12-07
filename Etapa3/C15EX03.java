package Etapa3;


public class C15EX03 {

    public static void main(String[] args) {

        C15EX02 eletronico1 = new C15EX02(
                "Notebook Dell Inspiron", 3500.00, 10, "Computadores", "7891234567890", "Dell", 24
        );

        C15EX02 eletronico2 = new C15EX02(
                "Smartphone Samsung Galaxy", 2200.00, 30, "Celulares", "7899876543210", "Samsung", 12
        );

        C15EX02 eletronico3 = new C15EX02();
        eletronico3.setNome("Smart TV LG 55\"");
        eletronico3.setPreco(2800.00);
        eletronico3.setQuantidade(5);
        eletronico3.setCategoria("Televisores");
        eletronico3.setCodigoBarras("7895555123456");
        eletronico3.setMarcaFabricante("LG");
        eletronico3.setGarantiaMeses(36);

        System.out.println("========== ELETRÔNICO 1 ==========");
        eletronico1.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + eletronico1.ValorTotalEstoque());
        eletronico1.VerificaGarantia(18);

        System.out.println("\n========== ELETRÔNICO 2 ==========");
        eletronico2.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + eletronico2.ValorTotalEstoque());
        eletronico2.VerificaGarantia(15);

        System.out.println("\n========== ELETRÔNICO 3 ==========");
        eletronico3.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + eletronico3.ValorTotalEstoque());
        eletronico3.VerificaGarantia(10);
    }
}
