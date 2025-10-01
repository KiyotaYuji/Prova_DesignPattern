package ex3;

import java.util.ArrayList;
import java.util.List;

public class TopicoNoticia implements Subject{
    private String nome;
    private List<Observer> observers;

    public TopicoNoticia(String nome) {
        this.nome = nome;
        this.observers = new ArrayList<>();
    }

    //Leitor se inscreve no tópico
    @Override
    public void adicionarObserver(Observer observer) {
        observers.add(observer);
    }

    //Leitor se desinscreve do tópico
    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    //Notifica todos os leitores inscritos no tópico
    @Override
    public void notificarObservers(String topico, String mensagem) {
        System.out.println("Nova noticia no tópico " + topico + ": " + mensagem);
        System.out.println("Notificando leitores inscritos...");

        for (Observer observer : observers) {
            observer.receberNotificacao(topico, mensagem);
        }
    }

    public String getNome() {
        return nome;
    }
}
