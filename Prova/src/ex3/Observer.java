package ex3;

public interface Observer {
    void receberNotificacao(String topico, String mensagem);
    String getNome();
}
