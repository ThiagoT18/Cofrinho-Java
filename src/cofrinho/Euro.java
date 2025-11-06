package cofrinho;

// Classe que representa moedas em Euro (EUR)
public class Euro extends Moeda {

    // Taxa de conversão para Real (você pode ajustar conforme desejar)
    private static final double COTACAO = 6.10;

    // Construtor da classe Euro
    public Euro(double valor) {
        super(valor);
    }

    // Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Euro: € " + String.format("%.2f", valor) +
                           " -> R$ " + String.format("%.2f", converter()));
    }

    // Converte Euro para Real
    @Override
    public double converter() {
        return valor * COTACAO;
    }
}
