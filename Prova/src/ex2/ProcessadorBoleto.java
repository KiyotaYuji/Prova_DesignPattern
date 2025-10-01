package ex2;

public class ProcessadorBoleto implements ProcessadorPagamento {
    private String codigoBarras;

    public ProcessadorBoleto(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void processar(double valor) {
        System.out.println("Gerando boleto de R$ " + valor + " - Código: " + codigoBarras);
    }

    @Override
    public String getTipo() {
        return "Boleto Bancário";
    }
}
