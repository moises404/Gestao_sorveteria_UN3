package entities;

public class Produto extends EntidadeBase {
    private String tipo; // Ex: Sorvete, Picolé, Milkshake
    private int idSabor; // Relacionamento com Sabor
    private double precoVenda;

    public Produto(int id, String tipo, int idSabor, double precoVenda) {
        super(id);
        this.tipo = tipo;
        this.idSabor = idSabor;
        this.precoVenda = precoVenda;
    }

    // Getters e Setters (Encapsulamento)
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getIdSabor() { return idSabor; }
    public void setIdSabor(int idSabor) { this.idSabor = idSabor; }
    public double getPrecoVenda() { return precoVenda; }
    public void setPrecoVenda(double precoVenda) { this.precoVenda = precoVenda; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Produto: %s (Sabor ID %d) | Venda: R$%.2f", 
            getId(), tipo, idSabor, precoVenda);
    }
}