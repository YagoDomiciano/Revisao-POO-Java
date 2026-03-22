public class ClienteMercado {
    private int id;
    private String nome;

    public ClienteMercado(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}