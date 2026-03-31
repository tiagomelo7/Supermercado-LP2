public class Main {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor("Fazendinha do Tiago", "170305", "Brasil");
        Fornecedor f2 = new Fornecedor("Dell", "020296", "EUA");
        ProdutoAlimenticio arroz = new ProdutoAlimenticio(
                "Arroz", 111, 15.0, f1, 3);
        ProdutoEletronico celular = new ProdutoEletronico(
                "Smartphone", 222, 1000.0, f2, 24);
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarItem(arroz);
        carrinho.adicionarItem(celular);
        carrinho.processarCompra();
    }
}