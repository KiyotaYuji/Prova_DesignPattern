package ex2;

public class ProcessadorBoletoFactory extends ProcessadorPagamentoFactory {
    @Override
    public ProcessadorPagamento criarProcessador(Object... params) {
        String codigoBarras = (String) params[0];
        return new ProcessadorBoleto(codigoBarras);
    }
}
