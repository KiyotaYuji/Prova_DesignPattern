package ex2;

public abstract class ProcessadorPagamentoFactory {
    public abstract ProcessadorPagamento criarProcessador(Object... params);
}
