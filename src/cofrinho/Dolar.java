package cofrinho;

// Classe que representa moedas em Dólar (USD)
public class Dolar extends Moeda {

    // Taxa de conversão para Real (você pode ajustar depois)
    private static final double COTACAO = 5.60;

    // Construtor da classe Dolar
    public Dolar(double valor) {
        super(valor);
    }

    // Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Dólar: $ " + String.format("%.2f", valor) +
                           " -> R$ " + String.format("%.2f", converter()));
    }

    // Converte Dólar para Real
    @Override
    public double converter() {
        return valor * COTACAO;
    }
}
