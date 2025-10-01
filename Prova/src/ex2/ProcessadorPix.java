package ex2;

public class ProcessadorPix implements ProcessadorPagamento {
    private String chavePix;

    public ProcessadorPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processar(double valor) {
        System.out.println("Processando PIX de R$ " + valor + " para chave: " + chavePix);
    }

    @Override
    public String getTipo() {
        return "PIX";
    }
}
