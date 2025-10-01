package Ex5;

public abstract class ModeloDocumento implements  DocumentoPrototype {

    protected String tipo;
    protected String cor;
    protected String fonte;
    protected String logotipo;
    protected String conteudo;

    public ModeloDocumento(String tipo){
        this.tipo = tipo;
        this.cor = "Preto e branco";
        this.fonte = "Arial";
        this.logotipo = "Nenhum";
    }

    @Override
    public void personalizar(String cor, String fonte, String logotipo) {
        this.cor = cor;
        this.fonte = fonte;
        this.logotipo = logotipo;
    }

    @Override
    public String gerar(){
        StringBuilder documento = new StringBuilder();
        documento.append("Tipo de Documento: ").append(tipo).append("\n");
        documento.append("Cor: ").append(cor).append("\n");
        documento.append("Fonte: ").append(fonte).append("\n");
        documento.append("Logotipo: ").append(logotipo).append("\n");
        documento.append("--------------------------\n");
        documento.append(conteudo).append("\n");
        documento.append("--------------------------\n");
        return documento.toString();
    }
}
