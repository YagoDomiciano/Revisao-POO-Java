import java.util.ArrayList;

public class Venda {
    private int id;
    private Cliente cliente; // agregação
    private ArrayList<ItemVenda> itens; // composição

    public Venda(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(int idItem, int quantidade, Produto produto) {
        ItemVenda item = new ItemVenda(idItem, quantidade, produto);
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemVenda item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        String texto = "Venda #" + id + "\n";
        texto += "Cliente: " + cliente.getNome() + "\n";
        texto += "Itens:\n";

        for (ItemVenda item : itens) {
            texto += "- " + item + "\n";
        }

        texto += "Total: R$ " + calcularTotal();

        return texto;
    }
}