package ex4;

public class EstatisticaDecorator extends RelatorioDecorator {

    public EstatisticaDecorator(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        String relatorioBase = super.gerar();
        return relatorioBase + gerarEstatistica();
    }

    private String gerarEstatistica() {
        //precisa acessar a lista de pedidos do relatorio base
        RelatorioBasico relatorioBasico = extrairRelatorioBasico(relatorio);
        if (relatorioBasico == null) {
            return "\nEstatisticas: N/A (RelatorioBasico nao encontrado)";
        }
        Double totalVendas = relatorioBasico.getPedidos().stream().mapToDouble(Pedido::getValor).sum();
        Double mediaVendas = relatorioBasico.getPedidos().stream().mapToDouble(Pedido::getValor).average().orElse(0.0);
        int totalPedidos = relatorioBasico.getPedidos().size();

        StringBuilder estatistica = new StringBuilder();
        estatistica.append("\nEstatisticas:");
        estatistica.append(String.format("Total de pedidos: %d\n", totalPedidos));
        estatistica.append(String.format("Total de vendas: %.2f\n", totalVendas));
        estatistica.append(String.format("Media de vendas: %.2f\n", mediaVendas));

        return estatistica.toString();

    }

    //metodo para extrair o relatorio basico de uma cadeia de decorators
    private RelatorioBasico extrairRelatorioBasico(Relatorio relatorio) {
        if (relatorio instanceof RelatorioBasico) {
            return (RelatorioBasico) relatorio;
        } else if (relatorio instanceof RelatorioDecorator) {
            return extrairRelatorioBasico(((RelatorioDecorator) relatorio).relatorio);
        }
        throw new RuntimeException("RelatorioBasico nao encontrado");

    }
}
