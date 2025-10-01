package ex4;

public class PDFDecorator extends RelatorioDecorator{

    public PDFDecorator(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        return super.gerar() + gerarPDF();
    }

    private String gerarPDF() {
        StringBuilder pdf = new StringBuilder();
        pdf.append("\n[PDF]\n");
        pdf.append("Relatorio gerado em formato PDF\n");
        return pdf.toString();
    }
}
