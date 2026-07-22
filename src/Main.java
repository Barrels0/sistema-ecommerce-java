import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Produto> carrinho = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=========================================");
            System.out.println("           BEM-VINDO À LOJA              ");
            System.out.println("1 - Fazer pedido (Adicionar produto)");
            System.out.println("2 - Resumo da compra");
            System.out.println("3 - Pagamento");
            System.out.println("0 - Sair");
            System.out.println("=========================================");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine();

                if (opcao == 0) {
                    System.out.println("Saindo da loja. Até logo!");
                    break;
                } else if (opcao == 1) {
                    System.out.print("Qual o tipo de produto? (1 - Físico | 2 - Digital): ");
                    int tpproduct = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Qual o nome do produto: ");
                    String nome = scanner.nextLine();

                    System.out.print("Qual o preço do produto: R$ ");
                    double preco = scanner.nextDouble();
                    scanner.nextLine();

                    if (tpproduct == 1) {
                        System.out.print("Qual o peso do produto (em kg): ");
                        double pesoEmKg = scanner.nextDouble();
                        scanner.nextLine();

                        carrinho.add(new Produtofisico(nome, preco, pesoEmKg));
                        System.out.println("Produto físico adicionado ao carrinho!");
                    } else if (tpproduct == 2) {
                        System.out.print("Qual o link de download: ");
                        String linkdownload = scanner.nextLine();

                        carrinho.add(new Produtodigital(nome, preco, linkdownload));
                        System.out.println("Produto digital adicionado ao carrinho!");
                    } else {
                        System.out.println("Opção de tipo inválida!");
                    }
                } else if (opcao == 2) {
                    System.out.println("\n==============================================");
                    System.out.println("🛒 RESUMO DO CARRINHO DE COMPRAS");
                    System.out.println("==============================================");

                    if (carrinho.isEmpty()) {
                        System.out.println("Seu carrinho está vazio!");
                    } else {
                        double totalfrete = 0;
                        double totalProdutos = 0;

                        for (Produto item : carrinho) {
                            double fretedoitem = item.calcularfrete();
                            totalProdutos += item.getPreco();
                            totalfrete += fretedoitem;

                            System.out.println("📦 Produto: " + item.getNome());
                            System.out.println("   Preço: R$ " + item.getPreco() + " | Frete: R$ " + fretedoitem);
                            System.out.println("----------------------------------------------");
                        }

                        System.out.println("\nTotal dos Produtos: R$ " + totalProdutos);
                        System.out.println("Total do Frete:     R$ " + totalfrete);
                        System.out.println("TOTAL A PAGAR:      R$ " + (totalProdutos + totalfrete));
                    }
                    System.out.println("==============================================");
                } else if (opcao == 3) {
                    double totalPagar = 0;
                    for (Produto item : carrinho) {
                        totalPagar += item.getPreco() + item.calcularfrete();
                    }

                    if (totalPagar == 0) {
                        System.out.println("❌ Carrinho vazio! Adicione produtos na opção 1 antes de pagar.");
                    } else {
                        System.out.println("\n=========================================");
                        System.out.println("💳 CAIXA DA LOJA - PROCESSANDO PAGAMENTO");
                        System.out.println("Total a pagar: R$ " + totalPagar);
                        System.out.println("=========================================");
                        System.out.print("Escolha a forma (1 - PIX | 2 - Cartão): ");
                        int forma = scanner.nextInt();
                        scanner.nextLine();

                        if (forma == 1) {
                            FormPagamento pagamento1 = new Pix("nickolas.merola@gmail.com");
                            pagamento1.processarpagamento(totalPagar);
                            carrinho.clear();
                        } else if (forma == 2) {
                            try {
                                System.out.println("Em quantas vezes você deseja parcelar: ");
                                int parcelas = scanner.nextInt();
                                scanner.nextLine();
                                FormPagamento pagamento2 = new CartaoCredito("5544-3322-1100-9988", parcelas);
                                pagamento2.processarpagamento(totalPagar);
                                carrinho.clear();
                            } catch (PagamentoInvalidoException erroDeNegocio) {
                                System.out.println(erroDeNegocio.getMessage());
                            }
                        } else {
                            System.out.println("Forma de pagamento inválida!");
                        }
                    }
                }
            }
            catch (Exception erro){
                    System.out.println("\n❌ Entrada inválida! Digite apenas os números do menu.");
                    scanner.nextLine();
                }
        }

        scanner.close();
    }
}