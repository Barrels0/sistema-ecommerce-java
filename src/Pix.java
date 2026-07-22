public class Pix implements FormPagamento {
    private String chavePix;
    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarpagamento(double valor) {
        valor -= 10;
        System.out.println("⚡ Pagamento via PIX processado com sucesso!");
        System.out.println("Chave Pix: " + chavePix +"\nValor cobrado: " + valor);
    }
}
