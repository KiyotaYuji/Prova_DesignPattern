package Ex5;

public class ModeloRelatorio extends ModeloDocumento{

    public ModeloRelatorio(){
        super("Relatório");
        this.conteudo = """
        Relatorio [tipo]
        --------------------------
        Perido: [Periodo de analise]
        Responsavel: [Nome do responsavel]
        --------------------------
        Resumo Executivo:
        [Resumo das principais informacoes do relatorio]
        --------------------------
        Analise Detalhada:
        [Detalhes e dados analisados]
        --------------------------
        Conclusoes:
        [Conclusoes e recomendacoes]
        --------------------------
        Anexos:
        [Lista de anexos, se houver]
        --------------------------
        """;
    }

    @Override
    public DocumentoPrototype clonar() {
        ModeloRelatorio clone = new ModeloRelatorio();
        clone.cor = this.cor;
        clone.fonte = this.fonte;
        clone.logotipo = this.logotipo;
        return clone;
    }
}
