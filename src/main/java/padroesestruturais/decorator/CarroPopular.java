package padroesestruturais.decorator;

public class CarroPopular implements Veiculo {

    private float custoDiaria;

    public CarroPopular(float custoDiaria) {
        this.custoDiaria = custoDiaria;
    }

    @Override
    public float getCustoDiaria() {
        return custoDiaria;
    }

    @Override
    public String getDescricao() {
        return "Carro Popular";
    }
}
