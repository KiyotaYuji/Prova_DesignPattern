package ex1;

public class TransporteAereo implements Transporte {

    private double peso; // em kg
    private String tipo = "Aéreo";
    private static final double precoPorKg = 10.0; // preço fixo por

    public TransporteAereo(double peso) {
        this.peso = peso;
    }

    @Override
    public double calcularPreco() {
        return peso * precoPorKg;
    }

    @Override
    public String getTipo() {
        return tipo;
    }
}
