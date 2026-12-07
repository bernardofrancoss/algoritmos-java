package Etapa3;
public class C15EX01 {

    // Atributos da classe (encapsulados com private)
    private String nome;
    private double preco;
    private int quantidade;
    private String categoria;
    private String codigoBarras;

    // Construtor padrão (sem parâmetros)
    public C15EX01() {
    }

    // Construtor com parâmetros
    public C15EX01(String nome, double preco, int quantidade, String categoria, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
        this.codigoBarras = codigoBarras;
    }

    // Método 1: Imprime os dados do produto
    public void ImprimeProduto() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: R$" + this.preco);
        System.out.println("Quantidade em estoque: " + this.quantidade);
        System.out.println("Categoria: " + this.categoria);
        System.out.println("Código de Barras: " + this.codigoBarras);
    }

    // Método 2: Calcula o valor total em estoque (preço * quantidade)
    public double ValorTotalEstoque() {
        return this.preco * this.quantidade;
    }

    // Método 3: Aplica um desconto (percentual) ao preço do produto
    public void AplicarDesconto(double percentual) {
        this.preco = this.preco - (this.preco * percentual / 100);
        System.out.println("Desconto de " + percentual + "% aplicado. Novo preço: R$" + this.preco);
    }

    // Getters
    public String getNome() { return this.nome; }
    public double getPreco() { return this.preco; }
    public int getQuantidade() { return this.quantidade; }
    public String getCategoria() { return this.categoria; }
    public String getCodigoBarras() { return this.codigoBarras; }

    // Setters
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }
}