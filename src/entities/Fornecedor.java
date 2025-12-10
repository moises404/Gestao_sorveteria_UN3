package entities;

public class Fornecedor extends EntidadeBase {
    private String nomeEmpresa;
    private String contato;
    
    public Fornecedor(int id, String nomeEmpresa, String contato) {
        super(id);
        this.nomeEmpresa = nomeEmpresa;
        this.contato = contato;
    }
    
    // Getters e Setters (Encapsulamento)
    public String getNomeEmpresa() { return nomeEmpresa; }
    public void setNomeEmpresa(String nomeEmpresa) { this.nomeEmpresa = nomeEmpresa; }
    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Fornecedor: %s | Contato: %s", 
            getId(), nomeEmpresa, contato);
    }
}