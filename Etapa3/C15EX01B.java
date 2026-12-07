
package Etapa3;
public class C15EX01B {

    public static void main(String[] args) {

        // Instanciando objeto 1 via construtor com parâmetros
        C15EX01 produto1 = new C15EX01("Notebook Dell", 3500.00, 10, "Eletrônicos", "7891234567890");

        // Instanciando objeto 2 via construtor padrão + setters
        C15EX01 produto2 = new C15EX01();
        produto2.setNome("Mouse Logitech");
        produto2.setPreco(150.00);
        produto2.setQuantidade(50);
        produto2.setCategoria("Periféricos");
        produto2.setCodigoBarras("7899876543210");

        // Instanciando objeto 3 via construtor com parâmetros
        C15EX01 produto3 = new C15EX01("Teclado Mecânico", 420.00, 25, "Periféricos", "7895555123456");

        // Imprimindo os produtos
        System.out.println("========== PRODUTO 1 ==========");
        produto1.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + produto1.ValorTotalEstoque());
        produto1.AplicarDesconto(10);

        System.out.println("\n========== PRODUTO 2 ==========");
        produto2.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + produto2.ValorTotalEstoque());
        produto2.AplicarDesconto(5);

        System.out.println("\n========== PRODUTO 3 ==========");
        produto3.ImprimeProduto();
        System.out.println("Valor total em estoque: R$" + produto3.ValorTotalEstoque());
        produto3.AplicarDesconto(15);
    }
}