package ex2;

public class Main {
    public static void main(String[] args) {
        // Criando as factories
        ProcessadorPagamentoFactory cartaoFactory = new ProcessadorCartaoCreditoFactory();
        ProcessadorPagamentoFactory boletoFactory = new ProcessadorBoletoFactory();
        ProcessadorPagamentoFactory pixFactory = new ProcessadorPixFactory();

        // Criando os processadores dinamicamente
        ProcessadorPagamento cartao = cartaoFactory.criarProcessador("1234-5678-9012-3456");
        ProcessadorPagamento boleto = boletoFactory.criarProcessador("12345.67890.12345.123456");
        ProcessadorPagamento pix = pixFactory.criarProcessador("usuario@email.com");

        // Processando pagamentos
        cartao.processar(150.00);
        boleto.processar(200.00);
        pix.processar(75.50);

        System.out.println("\nTipos de pagamento disponíveis:");
        System.out.println("- " + cartao.getTipo());
        System.out.println("- " + boleto.getTipo());
        System.out.println("- " + pix.getTipo());
    }
}
