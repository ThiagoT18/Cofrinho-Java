package cofrinho;

import java.util.Scanner;

// Classe principal com o menu interativo
public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();
        int opcao;

        do {
            System.out.println("\n=== MENU DO COFRINHO ===");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total em Reais");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nEscolha o tipo de moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    System.out.print("Tipo: ");
                    int tipo = sc.nextInt();

                    System.out.print("Digite o valor da moeda: ");
                    double valor = sc.nextDouble();

                    if (tipo == 1) {
                        cofrinho.adicionar(new Real(valor));
                    } else if (tipo == 2) {
                        cofrinho.adicionar(new Dolar(valor));
                    } else if (tipo == 3) {
                        cofrinho.adicionar(new Euro(valor));
                    } else {
                        System.out.println("Tipo inválido!");
                    }
                    break;

                case 2:
                    System.out.println("\nRemover moeda:");
                    System.out.print("Digite o tipo (Real, Dolar, Euro): ");
                    String tipoRemover = sc.next();
                    System.out.print("Digite o valor da moeda: ");
                    double valorRemover = sc.nextDouble();

                    boolean removido = cofrinho.remover(tipoRemover, valorRemover);
                    if (removido) {
                        System.out.println("Moeda removida com sucesso!");
                    } else {
                        System.out.println("Moeda não encontrada.");
                    }
                    break;

                case 3:
                    cofrinho.listar();
                    break;

                case 4:
                    double total = cofrinho.totalConvertido();
                    System.out.printf("Total convertido em Reais: R$ %.2f\n", total);
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
