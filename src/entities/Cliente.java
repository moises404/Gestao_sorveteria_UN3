package entities;

public class Cliente extends EntidadeBase {
    private String nome;
    private String telefone;
    
    public Cliente(int id, String nome, String telefone) {
        super(id);
        this.nome = nome;
        this.telefone = telefone;
    }
    
    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Cliente: %s | Tel: %s", 
            getId(), nome, telefone);
    }
}