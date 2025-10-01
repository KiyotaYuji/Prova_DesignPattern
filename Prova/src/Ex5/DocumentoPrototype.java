package Ex5;

public interface DocumentoPrototype {

    DocumentoPrototype clonar();
    String gerar();
    void personalizar(String cor, String fonte, String logotipo);
}
