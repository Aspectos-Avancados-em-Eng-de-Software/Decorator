package padroesestruturais.decorator;

public class CadeiraBebe extends VeiculoDecorator {

    public CadeiraBebe(Veiculo veiculo) {
        super(veiculo);
    }

    @Override
    public float getCustoAdicional() {
        return 10.0f;
    }

    @Override
    public String getNomeServico() {
        return "Cadeira de Bebê";
    }
}