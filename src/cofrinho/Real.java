/**
 * 
 */
package cofrinho;

/**
 * 
 */
public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    //Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Real: R$ " + String.format("%.2f", valor));
    }

    // Como já é Real, o valor é retornado diretamente
    @Override
    public double converter() {
        return valor;
    }
}