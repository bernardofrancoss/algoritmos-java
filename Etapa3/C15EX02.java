package Etapa3;


public class C15EX02 extends C15EX01 {

    private String marcaFabricante;
    private int garantiaMeses;

    public C15EX02() {
        super();
    }

    public C15EX02(String nome, double preco, int quantidade, String categoria,
                   String codigoBarras, String marcaFabricante, int garantiaMeses) {
        super(nome, preco, quantidade, categoria, codigoBarras);
        this.marcaFabricante = marcaFabricante;
        this.garantiaMeses = garantiaMeses;
    }

    public void ImprimeProduto() {
        super.ImprimeProduto();
        System.out.println("Fabricante: " + this.marcaFabricante);
        System.out.println("Garantia: " + this.garantiaMeses + " meses");
    }

    public boolean VerificaGarantia(int mesesDeUso) {
        if (mesesDeUso <= this.garantiaMeses) {
            System.out.println("Produto dentro da garantia. Meses restantes: " + (this.garantiaMeses - mesesDeUso));
            return true;
        } else {
            System.out.println("Garantia expirada há " + (mesesDeUso - this.garantiaMeses) + " meses.");
            return false;
        }
    }

    public String getMarcaFabricante() { return this.marcaFabricante; }
    public int getGarantiaMeses() { return this.garantiaMeses; }

    public void setMarcaFabricante(String marcaFabricante) { this.marcaFabricante = marcaFabricante; }
    public void setGarantiaMeses(int garantiaMeses) { this.garantiaMeses = garantiaMeses; }
}