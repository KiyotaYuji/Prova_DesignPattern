package ex2;

public class ProcessadorCartaoCreditoFactory extends ProcessadorPagamentoFactory {
    @Override
    public ProcessadorPagamento criarProcessador(Object... params) {
        String numeroCartao = (String) params[0];
        return new ProcessadorCartaoCredito(numeroCartao);
    }
}
