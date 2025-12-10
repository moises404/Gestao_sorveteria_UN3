package entities;

public class Sabor extends EntidadeBase {
    private String nome;
    private double precoBase;

    public Sabor(int id, String nome, double precoBase) {
        super(id);
        this.nome = nome;
        this.precoBase = precoBase;
    }

    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPrecoBase() { return precoBase; }
    public void setPrecoBase(double precoBase) { this.precoBase = precoBase; }
    
    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Sabor: %s | Preço Base: R$%.2f", 
            getId(), nome, precoBase);
    }
}