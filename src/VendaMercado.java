import java.util.ArrayList;

public class VendaMercado {
    private int id;
    private ClienteMercado cliente;
    private ArrayList<ItemVendaMercado> itens;

    public VendaMercado(int id, ClienteMercado cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(int idItem, int quantidade, ProdutoMercado produto) {
        ItemVendaMercado item = new ItemVendaMercado(idItem, quantidade, produto);
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemVendaMercado item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        String texto = "Venda #" + id + "\n";
        texto += "Cliente: " + cliente.getNome() + "\n";
        texto += "Itens:\n";

        for (ItemVendaMercado item : itens) {
            texto += "- " + item + "\n";
        }

        texto += "Total: R$ " + calcularTotal();

        return texto;
    }
}