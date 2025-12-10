package services;

// Gerencia as preferências do usuário apenas em memória
public class GerenciadorPreferencias implements IPreferencias {
    private String nomeExibicao = "Usuário Padrão";
    private String tema = "claro"; // claro ou escuro

    @Override
    public void setNomeExibicao(String nome) {
        this.nomeExibicao = nome;
    }

    @Override
    public String getNomeExibicao() {
        return nomeExibicao;
    }

    @Override
    public void setTema(String tema) {
        this.tema = tema;
    }

    @Override
    public String getTema() {
        return tema;
    }
    
    public void carregarPreferenciasIniciais() {
        System.out.println("🌟 Preferências carregadas (Em Memória).");
    }
}