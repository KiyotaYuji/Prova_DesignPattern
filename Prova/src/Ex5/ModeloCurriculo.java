package Ex5;

public class ModeloCurriculo extends ModeloDocumento{

    public ModeloCurriculo() {
        super("Currículo");
        this.conteudo = """
        Nome: [Seu Nome]
        Endereço: [Seu Endereço]
        Telefone: [Seu Telefone]
        Email: [Seu Email]
        
        Experiência Profissional:
        - [Cargo] na [Empresa] (Ano de Início - Ano de Término)
          Descrição das responsabilidades e conquistas.
        - [Cargo] na [Empresa] (Ano de Início - Ano de Término)
          Descrição das responsabilidades e conquistas.
          
          Formação Acadêmica:
        - [Grau Acadêmico] em [Curso], [Instituição] (Ano de Entrada - Ano de Conclusão)
        - [Grau Acadêmico] em [Curso], [Instituição] (Ano de Entrada - Ano de Conclusão)
        
        Habilidades:
        - Habilidade 1
        - Habilidade 2
        - Habilidade 3
                """;
    }

    @Override
    public DocumentoPrototype clonar() {
        ModeloCurriculo clone = new ModeloCurriculo();
        clone.cor = this.cor;
        clone.fonte = this.fonte;
        clone.logotipo = this.logotipo;
        return clone;
    }

}
