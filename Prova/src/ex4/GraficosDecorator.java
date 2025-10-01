package ex4;

public class GraficosDecorator extends RelatorioDecorator{

    public GraficosDecorator(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        return super.gerar() + adicionarGraficos();
    }

    private String adicionarGraficos() {
        StringBuilder graficos = new StringBuilder();
        graficos.append("\n[Graficos]\n");
        graficos.append("Grafico de vendas por mes\n");
        graficos.append("Grafico de produtos mais vendidos\n");
        return graficos.toString();
    }
}
