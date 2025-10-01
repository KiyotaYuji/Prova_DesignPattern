package ex3;

public class Main {

    public static void main(String[] args) {

        TopicoNoticia noticia1 = new TopicoNoticia("Politica");
        TopicoNoticia noticia2 = new TopicoNoticia("Esportes");
        TopicoNoticia noticia3 = new TopicoNoticia("Tecnologia");

        Leitor leitor1 = new Leitor("Alice");
        Leitor leitor2 = new Leitor("Bob");
        Leitor leitor3 = new Leitor("Charlie");

        System.out.println("\n--- Inscrição de Leitores ---");
        noticia1.adicionarObserver(leitor1);
        noticia1.adicionarObserver(leitor2);
        noticia2.adicionarObserver(leitor2);
        noticia2.adicionarObserver(leitor3);
        noticia3.adicionarObserver(leitor1);

        System.out.println("\n--- Publicação de Notícias ---");
        noticia1.notificarObservers(noticia1.getNome(), "Eleições 2024 se aproximam.");
        noticia2.notificarObservers(noticia2.getNome(), "Time X vence campeonato.");
        noticia3.notificarObservers(noticia3.getNome(), "Novo smartphone lançado.");

        System.out.println("\n--- Desinscrição de Leitores ---");
        noticia1.removerObserver(leitor2);
        noticia2.removerObserver(leitor3);

        System.out.println("\n--- Publicação de Novas Notícias ---");
        noticia1.notificarObservers(noticia1.getNome(), "Debate presidencial marcado.");
        noticia2.notificarObservers(noticia2.getNome(), "Jogador Y se transfere para Time Z.");
        noticia3.notificarObservers(noticia3.getNome(), "Avanços em IA impressionam.");
        
    }
}
