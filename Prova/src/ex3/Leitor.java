package ex3;

public class Leitor implements Observer {
    private String nome;

    public Leitor(String nome) {
        this.nome = nome;
    }

    @Override
    public void receberNotificacao(String topico, String mensagem) {
        System.out.println("Leitor " + nome + " recebeu notificação no tópico '" + topico + "': " + mensagem);
    }

    @Override
    public String getNome() {
        return nome;
    }
}
