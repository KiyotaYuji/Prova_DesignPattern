package ex1;

public class TransporteMaritimo implements Transporte{

    private double volume; // em m³
    private String tipo = "Marítimo";
    private static final double precoPorM3 = 5.0; // preço fixo por m³

    public TransporteMaritimo(double volume) {
        this.volume = volume;
    }

    @Override
    public double calcularPreco() {
        return volume * precoPorM3;
    }

    @Override
    public String getTipo() {
        return tipo;
    }
}
