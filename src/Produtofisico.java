public class Produtofisico extends Produto {
    double pesoEmKg;
    public Produtofisico(String nome, double preco, double pesoEmKg){
        super(nome,preco);
    }

    @Override
    public double calcularfrete() {
        return 15.00 + (this.pesoEmKg * 5.00);
    }
}
