package ex2;

public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    private String numeroCartao;

    public ProcessadorCartaoCredito(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento de R$ " + valor + " no cartão: " + numeroCartao);
    }

    @Override
    public String getTipo() {
        return "Cartão de Crédito";
    }
}
