package padroesestruturais.decorator;

public class GPS extends VeiculoDecorator {

    public GPS(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public float getCustoAdicional() {
        return 15.0f;
    }

    @Override
    public String getNomeServico() {
        return "GPS";
    }
}
