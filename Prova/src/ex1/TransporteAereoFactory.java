package ex1;

public class TransporteAereoFactory extends TransporteFactory {
    @Override
    public Transporte criarTransporte(double valor) {
        return new TransporteAereo(valor);
    }
}
