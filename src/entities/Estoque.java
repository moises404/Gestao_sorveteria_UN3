package entities;

public class Estoque extends EntidadeBase {
    private int idProduto;
    private int quantidade;
    
    public Estoque(int id, int idProduto, int quantidade) {
        super(id);
        this.idProduto = idProduto;
        this.quantidade = quantidade;
    }
    
    // Getters e Setters (Encapsulamento)
    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Produto ID: %d | Qtd: %d", 
            getId(), idProduto, quantidade);
    }
}