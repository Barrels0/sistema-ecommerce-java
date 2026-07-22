public class Produtodigital extends Produto{
    String linkdownload;
    public Produtodigital(String nome, double preco, String linkdownload){
        super(nome, preco);
    }

    @Override
    public double calcularfrete() {
        return 0.0;
    }
}
