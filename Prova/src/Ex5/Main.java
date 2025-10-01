package Ex5;

public class Main {

    public static void main(String[] args) {

        System.out.println("Modelos de documentos\n");

        DocumentoRegistry registry = new DocumentoRegistry();

        System.out.println("1- modelo original de curriculo");
        DocumentoPrototype curriculoOriginal = registry.getDocumento("curriculo");
        System.out.println(curriculoOriginal.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("2- curriculo personalizado1");
        DocumentoPrototype curriculoPersonalizado1 = registry.getDocumento("curriculo");
        curriculoPersonalizado1.personalizar("Colorido", "Times New Roman", "Logo da Empresa");
        System.out.println(curriculoPersonalizado1.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("3- curriculo personalizado2");
        DocumentoPrototype curriculoPersonalizado2 = registry.getDocumento("curriculo");
        curriculoPersonalizado2.personalizar("Azul", "Calibri", "Logo Pessoal");
        System.out.println(curriculoPersonalizado2.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("4- modelo original de relatorio");
        DocumentoPrototype relatorioOriginal = registry.getDocumento("relatorio");
        System.out.println(relatorioOriginal.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("5- relatorio personalizado1");
        DocumentoPrototype relatorioPersonalizado1 = registry.getDocumento("relatorio");
        relatorioPersonalizado1.personalizar("Verde", "Verdana", "Logo da Empresa");
        System.out.println(relatorioPersonalizado1.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("6- relatorio personalizado2");
        DocumentoPrototype relatorioPersonalizado2 = registry.getDocumento("relatorio");
        relatorioPersonalizado2.personalizar("Roxo", "Courier New", "Logo Pessoal");
        System.out.println(relatorioPersonalizado2.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("7- modelo original de proposta");
        DocumentoPrototype propostaOriginal = registry.getDocumento("proposta");
        System.out.println(propostaOriginal.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("8- proposta personalizada1");
        DocumentoPrototype propostaPersonalizada1 = registry.getDocumento("proposta");
        propostaPersonalizada1.personalizar("Laranja", "Georgia", "Logo da Empresa");
        System.out.println(propostaPersonalizada1.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        System.out.println("9- proposta personalizada2");
        DocumentoPrototype propostaPersonalizada2 = registry.getDocumento("proposta");
        propostaPersonalizada2.personalizar("Preto", "Helvetica", "Logo Pessoal");
        System.out.println(propostaPersonalizada2.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
}
