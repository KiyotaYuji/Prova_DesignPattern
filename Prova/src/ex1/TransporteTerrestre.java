package ex1;

public class TransporteTerrestre implements Transporte {
    private double distancia; // em km
    private String tipo = "Terrestre";
    private static final double precoPorKm = 2.5; // preço fixo por km

    public TransporteTerrestre(double distancia) {
        this.distancia = distancia;
    }

    @Override
    public double calcularPreco() {
        return distancia * precoPorKm;
    }

    @Override
    public String getTipo() {
        return tipo;
    }
}
