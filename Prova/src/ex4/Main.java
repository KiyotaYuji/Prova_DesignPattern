package ex4;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Pedido> pedidos = Arrays.asList(
                new Pedido("001", "Pedido de livros", 150.0)
                , new Pedido("002", "Pedido de eletrônicos", 300.0)
                , new Pedido("003", "Pedido de roupas", 200.0)
        );

        System.out.println("Demonstrações");

        //1. Relatório Básico
        Relatorio relatorioBasico = new RelatorioBasico(pedidos);
        System.out.println("\nRelatório Básico:");
        System.out.println(relatorioBasico.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        //2. Relatório com estatísticas
        Relatorio relatorioComEstatistica = new EstatisticaDecorator(relatorioBasico);
        System.out.println("\nRelatório com Estatísticas:");
        System.out.println(relatorioComEstatistica.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        //3. Relatório com graficos
        Relatorio relatorioComGraficos = new GraficosDecorator(relatorioBasico);
        System.out.println("\nRelatório com Gráficos:");
        System.out.println(relatorioComGraficos.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

        //4. Relatório completo (Estatísticas + Gráficos + PDF)
        Relatorio relatorioCompleto = new PDFDecorator(new GraficosDecorator(new EstatisticaDecorator(relatorioBasico)));
        System.out.println("\nRelatório Completo (Estatísticas + Gráficos + PDF):");
        System.out.println(relatorioCompleto.gerar());
        System.out.println("\n" + "=".repeat(60) + "\n");

    }
}
