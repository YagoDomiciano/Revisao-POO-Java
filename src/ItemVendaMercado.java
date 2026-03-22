public class ItemVendaMercado {
    private int id;
    private int quantidade;
    private ProdutoMercado produto;

    public ItemVendaMercado(int id, int quantidade, ProdutoMercado produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.produto = produto;
    }

    public double calcularSubtotal() {
        return quantidade * produto.getPreco();
    }

    @Override
    public String toString() {
        return produto.getNome() +
                " | Qtd: " + quantidade +
                " | Subtotal: R$ " + calcularSubtotal();
    }
}