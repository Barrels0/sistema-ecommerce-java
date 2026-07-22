import java.util.Scanner;
public class CartaoCredito implements FormPagamento {
    private String ncard;
    private int parcela;

    public CartaoCredito(String ncard,int parcela){
        if (parcela<=0 || parcela >12){
            throw new PagamentoInvalidoException("❌ Erro de Negócio: A quantidade de parcelas deve ser maior que zero e menor que 12!");
        }
        this.ncard = ncard;
        this.parcela = parcela;
    }

    @Override
    public void processarpagamento(double valor) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Em quantas parcelas você deseja fazer: ");
        int qtdparcelas = scanner.nextInt();
        if (qtdparcelas > 12 || qtdparcelas <= 0){
            System.out.println("Escolha uma quantidade entre 1 e 12 parcelas!");
            return;
        }
        else {
            double valorog = valor;
            valor /= qtdparcelas;
            System.out.println("💳 Pagamento no Cartão processado com sucesso!");
            System.out.println("Numero do cartão: " + ncard +"\nValor cobrado: " + valorog+"\nQuantidade de parcelas: "+qtdparcelas+"\nPreço das parcelas: "+valor);
        }
    }
}
