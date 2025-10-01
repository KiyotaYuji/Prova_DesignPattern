package ex2;

public class ProcessadorPixFactory extends ProcessadorPagamentoFactory {
    @Override
    public ProcessadorPagamento criarProcessador(Object... params) {
        String chavePix = (String) params[0];
        return new ProcessadorPix(chavePix);
    }
}
