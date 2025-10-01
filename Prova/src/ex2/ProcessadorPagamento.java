package ex2;

public interface ProcessadorPagamento {
    void processar(double valor);
    String getTipo();
}
