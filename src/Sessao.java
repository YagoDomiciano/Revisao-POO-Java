import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sessao {
    private int id;
    private LocalDateTime horario;
    private int sala;

    // Agregação
    private Filme filme;

    // Composição
    private ArrayList<Ingresso> ingressos;

    public Sessao(int id, LocalDateTime horario, int sala) {
        this.id = id;
        this.horario = horario;
        this.sala = sala;
        this.ingressos = new ArrayList<>();
    }

    // Agregação
    public void vincularFilme(Filme f) {
        this.filme = f;
    }

    // Composição
    public void venderIngresso(int id, String assento, String tipo, float preco) {
        Ingresso ingresso = new Ingresso(id, assento, tipo, preco);
        ingressos.add(ingresso);
    }

    @Override
    public String toString() {
        String texto = "Sessão #" + id + "\n";
        texto += "Sala: " + sala + "\n";
        texto += "Horário: " + horario + "\n";
        texto += "Filme: " + filme + "\n";
        texto += "Ingressos:\n";

        for (Ingresso i : ingressos) {
            texto += "- " + i + "\n";
        }

        return texto;
    }
}