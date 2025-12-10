package entities;

public class Funcionario extends EntidadeBase {
    private String nome;
    private String cargo; // Ex: Atendente, Gerente
    
    public Funcionario(int id, String nome, String cargo) {
        super(id);
        this.nome = nome;
        this.cargo = cargo;
    }
    
    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Funcionário: %s | Cargo: %s", 
            getId(), nome, cargo);
    }
}