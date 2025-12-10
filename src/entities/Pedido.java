package entities;

import java.time.LocalDateTime;

public class Pedido extends EntidadeBase {
    private int idCliente;
    private LocalDateTime dataHora;
    private double valorTotal;
    
    public Pedido(int id, int idCliente, double valorTotal) {
        super(id);
        this.idCliente = idCliente;
        this.dataHora = LocalDateTime.now();
        this.valorTotal = valorTotal;
    }
    
    // Getters e Setters (Encapsulamento)
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public double getValorTotal() { return valorTotal; }

    @Override
    public String getDadosParaExibicao() {
        return String.format("ID: %d | Cliente ID: %d | Data: %s | Total: R$%.2f", 
            getId(), idCliente, dataHora.toLocalTime().toString(), valorTotal);
    }
}