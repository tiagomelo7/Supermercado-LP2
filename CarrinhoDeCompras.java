import java.util.ArrayList;
public class CarrinhoDeCompras {
    private ArrayList<Produto> itens;
    public CarrinhoDeCompras() {
        itens = new ArrayList<>();
    }
    public void adicionarItem(Produto produto) {
        itens.add(produto);
    }
    public void processarCompra() {
        double total = 0;
        System.out.println("=NOTINHA=");
        for (Produto p : itens) {
            p.exibirResumo();
            double precoFinal = p.calcularPrecoFinal();
System.out.printf("Preço Final: R$ %.2f\n", precoFinal);
            System.out.println("--------------------------");
            total += precoFinal;
        }
      System.out.printf("TOTAL A PAGAR: R$ %.2f\n", total);
    }
}