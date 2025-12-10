package entities;

public class Promocao extends EntidadeBase {
    private String nome;
    private double desconto; // Ex: 0.15 para 15%
    
    public Promocao(int id, String nome, double desconto) {
        super(id);
        this.nome = nome;
        this.desconto = desconto;
    }
    
    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getDesconto() { return desconto; }
    public void setDesconto(double desconto) { this.desconto = desconto; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Promoção: %s | Desconto: %.0f%%", 
            getId(), nome, desconto * 100);
    }
}