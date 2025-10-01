package ex1;

public class TransporteMaritimoFactory extends TransporteFactory{

    @Override
    public Transporte criarTransporte(double valor) {
        return new TransporteMaritimo(valor);
    }
}
