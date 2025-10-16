package padroesestruturais.decorator;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoTest {

    @Test
    void deveRetornarCustoDiariaCarroPopular() {
        Veiculo veiculo = new CarroPopular(50.0f);
        assertEquals(50.0f, veiculo.getCustoDiaria());
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComGPS() {
        Veiculo veiculo = new GPS(new CarroPopular(50.0f));
        assertEquals(65.0f, veiculo.getCustoDiaria()); // 50 + 15
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComSeguroTotal() {
        Veiculo veiculo = new SeguroTotal(new CarroPopular(50.0f));
        assertEquals(80.0f, veiculo.getCustoDiaria()); // 50 + 30
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComCadeiraBebe() {
        Veiculo veiculo = new CadeiraBebe(new CarroPopular(50.0f));
        assertEquals(60.0f, veiculo.getCustoDiaria()); // 50 + 10
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComGPSeSeguroTotal() {
        Veiculo veiculo = new GPS(new SeguroTotal(new CarroPopular(50.0f)));
        assertEquals(95.0f, veiculo.getCustoDiaria()); // 50 + 30 + 15
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComGPSeCadeiraBebe() {
        Veiculo veiculo = new GPS(new CadeiraBebe(new CarroPopular(50.0f)));
        assertEquals(75.0f, veiculo.getCustoDiaria()); // 50 + 10 + 15
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComSeguroTotaleCadeiraBebe() {
        Veiculo veiculo = new SeguroTotal(new CadeiraBebe(new CarroPopular(50.0f)));
        assertEquals(90.0f, veiculo.getCustoDiaria()); // 50 + 10 + 30
    }

    @Test
    void deveRetornarCustoDiariaCarroPopularComTodosServicos() {
        Veiculo veiculo = new GPS(new SeguroTotal(new CadeiraBebe(new CarroPopular(50.0f))));
        assertEquals(105.0f, veiculo.getCustoDiaria()); // 50 + 10 + 30 + 15
    }

    @Test
    void deveRetornarDescricaoCarroPopular() {
        Veiculo veiculo = new CarroPopular(50.0f);
        assertEquals("Carro Popular", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComGPS() {
        Veiculo veiculo = new GPS(new CarroPopular(50.0f));
        assertEquals("Carro Popular + GPS", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComSeguroTotal() {
        Veiculo veiculo = new SeguroTotal(new CarroPopular(50.0f));
        assertEquals("Carro Popular + Seguro Total", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComCadeiraBebe() {
        Veiculo veiculo = new CadeiraBebe(new CarroPopular(50.0f));
        assertEquals("Carro Popular + Cadeira de Bebê", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComGPSeSeguroTotal() {
        Veiculo veiculo = new GPS(new SeguroTotal(new CarroPopular(50.0f)));
        assertEquals("Carro Popular + Seguro Total + GPS", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComGPSeCadeiraBebe() {
        Veiculo veiculo = new GPS(new CadeiraBebe(new CarroPopular(50.0f)));
        assertEquals("Carro Popular + Cadeira de Bebê + GPS", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComSeguroTotaleCadeiraBebe() {
        Veiculo veiculo = new SeguroTotal(new CadeiraBebe(new CarroPopular(50.0f)));
        assertEquals("Carro Popular + Cadeira de Bebê + Seguro Total", veiculo.getDescricao());
    }

    @Test
    void deveRetornarDescricaoCarroPopularComTodosServicos() {
        Veiculo veiculo = new GPS(new SeguroTotal(new CadeiraBebe(new CarroPopular(50.0f))));
        assertEquals("Carro Popular + Cadeira de Bebê + Seguro Total + GPS", veiculo.getDescricao());
    }
}

