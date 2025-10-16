package padroesestruturais.decorator;

public abstract class VeiculoDecorator implements Veiculo {

    private Veiculo veiculo;
    public String descricao;

    public VeiculoDecorator(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public abstract float getCustoAdicional();

    @Override
    public float getCustoDiaria() {
        return this.veiculo.getCustoDiaria() + this.getCustoAdicional();
    }

    public abstract String getNomeServico();

    @Override
    public String getDescricao() {
        return this.veiculo.getDescricao() + " + " + this.getNomeServico();
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

