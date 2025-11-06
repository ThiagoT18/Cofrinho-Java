package cofrinho;

import java.util.ArrayList;
import java.util.Iterator;

// Classe responsável por gerenciar as moedas dentro do cofrinho
public class Cofrinho {

    // Lista que armazena todas as moedas
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    // Adiciona uma moeda ao cofrinho
    public void adicionar(Moeda m) {
        listaMoedas.add(m);
        System.out.println("✅ Moeda adicionada com sucesso!");
    }

    // Remove uma moeda específica do cofrinho (tipo + valor)
    public boolean remover(String tipo, double valor) {
        Iterator<Moeda> it = listaMoedas.iterator();

        while (it.hasNext()) {
            Moeda m = it.next();
            String nomeClasse = m.getClass().getSimpleName().toLowerCase();

            // Se o tipo e o valor coincidirem, remove
            if (nomeClasse.equals(tipo.toLowerCase()) && Double.compare(m.valor, valor) == 0) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Lista todas as moedas do cofrinho
    public void listar() {
        if (listaMoedas.isEmpty()) {
            System.out.println("💡 O cofrinho está vazio!");
            return;
        }

        System.out.println("\n--- Moedas no Cofrinho ---");
        for (Moeda m : listaMoedas) {
            m.info(); // chama o método polimórfico
        }
    }

    // Calcula o total convertido em reais
    public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;
    }

    // Mostra a quantidade de moedas
    public int quantidade() {
        return listaMoedas.size();
    }
}
