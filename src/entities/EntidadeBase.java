package entities;

public abstract class EntidadeBase {
    protected int id; // Encapsulamento

    public EntidadeBase(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Método abstrato para representação de dados
    public abstract String getDadosParaExibicao();
}