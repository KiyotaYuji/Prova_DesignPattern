package ex4;

import java.util.List;

public class RelatorioBasico implements Relatorio{
    private List<Pedido> pedidos;

    public RelatorioBasico(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String gerar() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("Relatorio de vendas");
        relatorio.append("\nLista de Pedidos:\n");

        for (Pedido pedido : pedidos) {
            relatorio.append(". ").append(pedido.toString()).append("\n");
        }
        return relatorio.toString();
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }
}
