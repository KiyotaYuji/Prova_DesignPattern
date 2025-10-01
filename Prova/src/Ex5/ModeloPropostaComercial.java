package Ex5;

public class ModeloPropostaComercial extends ModeloDocumento{

    public ModeloPropostaComercial() {
        super("Proposta Comercial");
        this.conteudo = """
        Proposta Comercial nº [Numero]
        Data: [Data]
        
        Prezado(a) [Nome do Cliente],
        Temos o prazer de apresentar nossa proposta comercial para [Descrição do Produto/Serviço].
        Acreditamos que nossa oferta atenderá às suas necessidades e expectativas.
        Detalhes da Proposta:
        - Produto/Serviço: [Descrição detalhada]
        - Preço: [Valor]
        - Condições de Pagamento: [Detalhes]
        - Prazo de Entrega: [Data ou Período]
        - Garantia: [Detalhes da Garantia]
        
        Estamos à disposição para discutir quaisquer dúvidas ou ajustes necessários.
        Agradecemos pela oportunidade de colaborar com sua empresa.
        Atenciosamente,
        [Seu Nome]
        [Seu Cargo]
        [Nome da Empresa]
        [Contato: Telefone/Email]
                """;
    }

    @Override
    public DocumentoPrototype clonar() {
        ModeloPropostaComercial clonar = new ModeloPropostaComercial();
        clonar.cor = this.cor;
        clonar.fonte = this.fonte;
        clonar.logotipo = this.logotipo;
        return clonar;
    }
}
