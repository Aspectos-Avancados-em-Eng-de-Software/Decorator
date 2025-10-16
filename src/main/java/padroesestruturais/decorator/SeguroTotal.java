package padroesestruturais.decorator;

public class SeguroTotal extends VeiculoDecorator {

    public SeguroTotal(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public float getCustoAdicional() {
        return 30.0f;
    }

    @Override
    public String getNomeServico() {
        return "Seguro Total";
    }
}
